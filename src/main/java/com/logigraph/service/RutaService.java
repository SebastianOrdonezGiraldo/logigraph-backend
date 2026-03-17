package com.logigraph.service;

import com.logigraph.dto.RutaResponse;
import com.logigraph.exception.BadRequestException;
import com.logigraph.exception.ResourceNotFoundException;
import com.logigraph.graph.Arista;
import com.logigraph.graph.CriterioPeso;
import com.logigraph.graph.Grafo;
import com.logigraph.graph.ResultadoRuta;
import com.logigraph.mapper.RutaMapper;
import com.logigraph.model.Conexion;
import com.logigraph.model.NodoLogistico;
import com.logigraph.repository.ConexionRepository;
import com.logigraph.repository.NodoRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Locale;

@Service
public class RutaService {
	private final NodoRepository nodoRepository;
	private final ConexionRepository conexionRepository;

	public RutaService(NodoRepository nodoRepository, ConexionRepository conexionRepository) {
		this.nodoRepository = nodoRepository;
		this.conexionRepository = conexionRepository;
	}

	public RutaResponse calcularRuta(Long origenId, Long destinoId, String criterio) {
		validarNodo(origenId, "origenId");
		validarNodo(destinoId, "destinoId");

		CriterioPeso criterioEnum = normalizarCriterio(criterio);
		Grafo grafo = construirGrafoTemporal();
		ResultadoRuta resultado = grafo.dijkstra(origenId, destinoId, criterioEnum);

		if (resultado.getRuta() == null || resultado.getRuta().isEmpty()) {
			return new RutaResponse(origenId, destinoId, new ArrayList<>(), 0.0, criterioEnum.name(), 0);
		}

		return RutaMapper.toResponse(origenId, destinoId, resultado, criterioEnum.name());
	}

	private CriterioPeso normalizarCriterio(String criterio) {
		if (criterio == null || criterio.trim().isEmpty()) {
			return CriterioPeso.DISTANCIA;
		}

		String criterioNormalizado = criterio.trim().toUpperCase(Locale.ROOT);
		try {
			return CriterioPeso.valueOf(criterioNormalizado);
		} catch (IllegalArgumentException ex) {
			throw new BadRequestException("Criterio invalido. Usa DISTANCIA, TIEMPO o COSTO");
		}
	}

	private Grafo construirGrafoTemporal() {
		Grafo grafo = new Grafo();

		for (NodoLogistico nodo : nodoRepository.findAll()) {
			if (nodo.getId() != null) {
				grafo.agregarNodo(nodo.getId());
			}
		}

		for (Conexion conexion : conexionRepository.findAll()) {
			if (conexion.getOrigenId() == null) {
				continue;
			}
			Arista arista = new Arista(
					conexion.getDestinoId(),
					conexion.getDistancia(),
					conexion.getTiempo(),
					conexion.getCosto()
			);
			grafo.agregarConexion(conexion.getOrigenId(), arista);
		}

		return grafo;
	}

	private void validarNodo(Long id, String campo) {
		if (id == null) {
			throw new BadRequestException("El " + campo + " es obligatorio");
		}
		if (!nodoRepository.existsById(id)) {
			throw new ResourceNotFoundException("Nodo no encontrado con id: " + id);
		}
	}
}
