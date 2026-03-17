package com.logigraph.controller;

import com.logigraph.dto.CrearNodoRequest;
import com.logigraph.dto.NodoResponse;
import com.logigraph.service.NodoService;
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
@RequestMapping("/api/nodos")
public class NodoController {
	private final NodoService nodoService;

	public NodoController(NodoService nodoService) {
		this.nodoService = nodoService;
	}

	@PostMapping
	public ResponseEntity<NodoResponse> crearNodo(@Valid @RequestBody CrearNodoRequest request) {
		NodoResponse response = nodoService.crearNodo(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@GetMapping
	public List<NodoResponse> listarNodos() {
		return nodoService.listarNodos();
	}

	@GetMapping("/{id}")
	public NodoResponse obtenerNodo(@PathVariable Long id) {
		return nodoService.obtenerNodo(id);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarNodo(@PathVariable Long id) {
		nodoService.eliminarNodo(id);
		return ResponseEntity.noContent().build();
	}
}
