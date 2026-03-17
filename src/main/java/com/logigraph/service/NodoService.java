package com.logigraph.service;

import com.logigraph.dto.CrearNodoRequest;
import com.logigraph.dto.NodoResponse;
import com.logigraph.exception.BadRequestException;
import com.logigraph.exception.ResourceNotFoundException;
import com.logigraph.mapper.NodoMapper;
import com.logigraph.model.Conexion;
import com.logigraph.model.NodoLogistico;
import com.logigraph.repository.ConexionRepository;
import com.logigraph.repository.NodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NodoService {
	private final NodoRepository nodoRepository;
	private final ConexionRepository conexionRepository;

	public NodoService(NodoRepository nodoRepository, ConexionRepository conexionRepository) {
		this.nodoRepository = nodoRepository;
		this.conexionRepository = conexionRepository;
	}

	public NodoResponse crearNodo(CrearNodoRequest request) {
		validarRequestCreacion(request);

		NodoLogistico nodo = new NodoLogistico();
		nodo.setNombre(request.getNombre().trim());
		nodo.setTipo(request.getTipo());
		nodo.setDireccion(request.getDireccion());

		return NodoMapper.toResponse(nodoRepository.save(nodo));
	}

	public List<NodoResponse> listarNodos() {
		return nodoRepository.findAll().stream()
				.map(NodoMapper::toResponse)
				.toList();
	}

	public NodoResponse obtenerNodo(Long id) {
		validarId(id, "id");
		NodoLogistico nodo = nodoRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Nodo no encontrado con id: " + id));
		return NodoMapper.toResponse(nodo);
	}

	public void eliminarNodo(Long id) {
		validarId(id, "id");
		if (!nodoRepository.existsById(id)) {
			throw new ResourceNotFoundException("Nodo no encontrado con id: " + id);
		}

		List<Conexion> conexionesAsociadas = conexionRepository.findByNodoId(id);
		for (Conexion conexion : conexionesAsociadas) {
			if (conexion.getId() != null) {
				conexionRepository.deleteById(conexion.getId());
			}
		}

		nodoRepository.deleteById(id);
	}

	private void validarRequestCreacion(CrearNodoRequest request) {
		if (request == null) {
			throw new BadRequestException("El cuerpo de la solicitud es obligatorio");
		}
		if (request.getNombre() == null || request.getNombre().trim().isEmpty()) {
			throw new BadRequestException("El nombre del nodo es obligatorio");
		}
		if (request.getTipo() == null) {
			throw new BadRequestException("El tipo del nodo es obligatorio");
		}
	}

	private void validarId(Long id, String campo) {
		if (id == null) {
			throw new BadRequestException("El " + campo + " es obligatorio");
		}
	}
}
