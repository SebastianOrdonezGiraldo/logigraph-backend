package com.logigraph.service;

import com.logigraph.dto.ConexionResponse;
import com.logigraph.dto.CrearConexionRequest;
import com.logigraph.exception.BadRequestException;
import com.logigraph.exception.ResourceNotFoundException;
import com.logigraph.mapper.ConexionMapper;
import com.logigraph.model.Conexion;
import com.logigraph.repository.ConexionRepository;
import com.logigraph.repository.NodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConexionService {
	private final ConexionRepository conexionRepository;
	private final NodoRepository nodoRepository;

	public ConexionService(ConexionRepository conexionRepository, NodoRepository nodoRepository) {
		this.conexionRepository = conexionRepository;
		this.nodoRepository = nodoRepository;
	}

	public ConexionResponse crearConexion(CrearConexionRequest request) {
		validarRequestCreacion(request);

		Conexion conexion = new Conexion();
		conexion.setOrigenId(request.getOrigenId());
		conexion.setDestinoId(request.getDestinoId());
		conexion.setDistancia(request.getDistancia());
		conexion.setTiempo(request.getTiempo());
		conexion.setCosto(request.getCosto());

		return ConexionMapper.toResponse(conexionRepository.save(conexion));
	}

	public List<ConexionResponse> listarConexiones() {
		return conexionRepository.findAll().stream()
				.map(ConexionMapper::toResponse)
				.toList();
	}

	public ConexionResponse obtenerConexion(Long id) {
		validarId(id, "id");
		Conexion conexion = conexionRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Conexion no encontrada con id: " + id));
		return ConexionMapper.toResponse(conexion);
	}

	public void eliminarConexion(Long id) {
		validarId(id, "id");
		if (!conexionRepository.existsById(id)) {
			throw new ResourceNotFoundException("Conexion no encontrada con id: " + id);
		}
		conexionRepository.deleteById(id);
	}

	private void validarRequestCreacion(CrearConexionRequest request) {
		if (request == null) {
			throw new BadRequestException("El cuerpo de la solicitud es obligatorio");
		}
		if (request.getOrigenId() == null) {
			throw new BadRequestException("El origenId es obligatorio");
		}
		if (request.getDestinoId() == null) {
			throw new BadRequestException("El destinoId es obligatorio");
		}
		if (request.getOrigenId().equals(request.getDestinoId())) {
			throw new BadRequestException("El origen y destino no pueden ser iguales");
		}
		if (request.getDistancia() < 0 || request.getTiempo() < 0 || request.getCosto() < 0) {
			throw new BadRequestException("Distancia, tiempo y costo deben ser mayores o iguales a 0");
		}
		if (!nodoRepository.existsById(request.getOrigenId())) {
			throw new BadRequestException("El nodo de origen no existe: " + request.getOrigenId());
		}
		if (!nodoRepository.existsById(request.getDestinoId())) {
			throw new BadRequestException("El nodo de destino no existe: " + request.getDestinoId());
		}
	}

	private void validarId(Long id, String campo) {
		if (id == null) {
			throw new BadRequestException("El " + campo + " es obligatorio");
		}
	}
}
