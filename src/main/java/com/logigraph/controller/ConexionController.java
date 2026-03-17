package com.logigraph.controller;

import com.logigraph.dto.ConexionResponse;
import com.logigraph.dto.CrearConexionRequest;
import com.logigraph.service.ConexionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/conexiones")
public class ConexionController {
	private final ConexionService conexionService;

	public ConexionController(ConexionService conexionService) {
		this.conexionService = conexionService;
	}

	@PostMapping
	public ResponseEntity<ConexionResponse> crearConexion(@Valid @RequestBody CrearConexionRequest request) {
		ConexionResponse response = conexionService.crearConexion(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@GetMapping
	public List<ConexionResponse> listarConexiones() {
		return conexionService.listarConexiones();
	}

	@GetMapping("/{id}")
	public ConexionResponse obtenerConexion(@PathVariable Long id) {
		return conexionService.obtenerConexion(id);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarConexion(@PathVariable Long id) {
		conexionService.eliminarConexion(id);
		return ResponseEntity.noContent().build();
	}
}
