package com.logigraph.dto;

import java.util.ArrayList;
import java.util.List;

public class RecorridoResponse {
	private Long nodoInicio;
	private List<Long> recorrido;
	private int totalVisitados;

	public RecorridoResponse() {
		this.recorrido = new ArrayList<>();
	}

	public RecorridoResponse(Long nodoInicio, List<Long> recorrido, int totalVisitados) {
		this.nodoInicio = nodoInicio;
		this.recorrido = recorrido;
		this.totalVisitados = totalVisitados;
	}

	public Long getNodoInicio() {
		return nodoInicio;
	}

	public void setNodoInicio(Long nodoInicio) {
		this.nodoInicio = nodoInicio;
	}

	public List<Long> getRecorrido() {
		return recorrido;
	}

	public void setRecorrido(List<Long> recorrido) {
		this.recorrido = recorrido;
	}

	public int getTotalVisitados() {
		return totalVisitados;
	}

	public void setTotalVisitados(int totalVisitados) {
		this.totalVisitados = totalVisitados;
	}
}
