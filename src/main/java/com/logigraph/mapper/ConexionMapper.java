package com.logigraph.mapper;

import com.logigraph.dto.ConexionResponse;
import com.logigraph.model.Conexion;

public final class ConexionMapper {

	private ConexionMapper() {
	}

	public static ConexionResponse toResponse(Conexion conexion) {
		if (conexion == null) {
			return null;
		}

		return new ConexionResponse(
				conexion.getId(),
				conexion.getOrigenId(),
				conexion.getDestinoId(),
				conexion.getDistancia(),
				conexion.getTiempo(),
				conexion.getCosto()
		);
	}
}
