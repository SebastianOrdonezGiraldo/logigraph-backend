package com.logigraph.mapper;

import com.logigraph.dto.NodoResponse;
import com.logigraph.model.NodoLogistico;

public final class NodoMapper {

	private NodoMapper() {
	}

	public static NodoResponse toResponse(NodoLogistico nodo) {
		if (nodo == null) {
			return null;
		}

		String tipo = nodo.getTipo() != null ? nodo.getTipo().name() : null;
		return new NodoResponse(nodo.getId(), nodo.getNombre(), tipo, nodo.getDireccion());
	}
}
