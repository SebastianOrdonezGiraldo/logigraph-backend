package com.logigraph.service;

import com.logigraph.dto.RecorridoResponse;
import com.logigraph.exception.BadRequestException;
import com.logigraph.exception.ResourceNotFoundException;
import com.logigraph.graph.Arista;
import com.logigraph.graph.Grafo;
import com.logigraph.model.Conexion;
import com.logigraph.model.NodoLogistico;
import com.logigraph.repository.ConexionRepository;
import com.logigraph.repository.NodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GrafoService {
	private final NodoRepository nodoRepository;
	private final ConexionRepository conexionRepository;

	public GrafoService(NodoRepository nodoRepository, ConexionRepository conexionRepository) {
		this.nodoRepository = nodoRepository;
		this.conexionRepository = conexionRepository;
	}

	public List<Long> obtenerVecinos(Long id) {
		validarNodoExiste(id);
		Grafo grafo = construirGrafoTemporal();
		return grafo.obtenerVecinos(id);
	}

	public boolean existeRuta(Long origenId, Long destinoId) {
		validarNodoExiste(origenId);
		validarNodoExiste(destinoId);
		Grafo grafo = construirGrafoTemporal();
		return grafo.existeRuta(origenId, destinoId);
	}

	public RecorridoResponse bfs(Long origenId) {
		validarNodoExiste(origenId);
		Grafo grafo = construirGrafoTemporal();
		List<Long> recorrido = grafo.bfs(origenId);
		return new RecorridoResponse(origenId, recorrido, recorrido.size());
	}

	public RecorridoResponse dfs(Long origenId) {
		validarNodoExiste(origenId);
		Grafo grafo = construirGrafoTemporal();
		List<Long> recorrido = grafo.dfs(origenId);
		return new RecorridoResponse(origenId, recorrido, recorrido.size());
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

	private void validarNodoExiste(Long id) {
		if (id == null) {
			throw new BadRequestException("El id del nodo es obligatorio");
		}
		if (!nodoRepository.existsById(id)) {
			throw new ResourceNotFoundException("Nodo no encontrado con id: " + id);
		}
	}
}
