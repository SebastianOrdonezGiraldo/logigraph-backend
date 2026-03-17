package com.logigraph.controller;

import com.logigraph.dto.RecorridoResponse;
import com.logigraph.dto.RutaResponse;
import com.logigraph.service.GrafoService;
import com.logigraph.service.RutaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/grafo")
public class GrafoController {
	private final GrafoService grafoService;
	private final RutaService rutaService;

	public GrafoController(GrafoService grafoService, RutaService rutaService) {
		this.grafoService = grafoService;
		this.rutaService = rutaService;
	}

	@GetMapping("/vecinos/{id}")
	public List<Long> obtenerVecinos(@PathVariable Long id) {
		return grafoService.obtenerVecinos(id);
	}

	@GetMapping("/existe-ruta")
	public Map<String, Object> existeRuta(@RequestParam Long origenId, @RequestParam Long destinoId) {
		boolean existeRuta = grafoService.existeRuta(origenId, destinoId);

		Map<String, Object> response = new LinkedHashMap<>();
		response.put("origenId", origenId);
		response.put("destinoId", destinoId);
		response.put("existeRuta", existeRuta);
		return response;
	}

	@GetMapping("/bfs/{id}")
	public RecorridoResponse bfs(@PathVariable Long id) {
		return grafoService.bfs(id);
	}

	@GetMapping("/dfs/{id}")
	public RecorridoResponse dfs(@PathVariable Long id) {
		return grafoService.dfs(id);
	}

	@GetMapping("/ruta-corta")
	public RutaResponse rutaCorta(
			@RequestParam Long origenId,
			@RequestParam Long destinoId,
			@RequestParam(required = false) String criterio
	) {
		return rutaService.calcularRuta(origenId, destinoId, criterio);
	}
}
