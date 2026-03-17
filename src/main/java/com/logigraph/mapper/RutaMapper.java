package com.logigraph.mapper;

import com.logigraph.dto.RutaResponse;
import com.logigraph.graph.ResultadoRuta;

import java.util.ArrayList;
import java.util.List;

public final class RutaMapper {

	private RutaMapper() {
	}

	public static RutaResponse toResponse(Long origenId, Long destinoId, ResultadoRuta resultado, String criterioUsado) {
		List<Long> ruta = new ArrayList<>();
		double pesoTotal = 0.0;
		int cantidadSaltos = 0;

		if (resultado != null) {
			if (resultado.getRuta() != null) {
				ruta = new ArrayList<>(resultado.getRuta());
			}
			pesoTotal = resultado.getPesoTotal();
			cantidadSaltos = resultado.getCantidadSaltos();
		}

		return new RutaResponse(origenId, destinoId, ruta, pesoTotal, criterioUsado, cantidadSaltos);
	}
}
