package com.logigraph.dto;

public class RutaRequest {
	private Long origenId;
	private Long destinoId;
	private String criterio;

	public RutaRequest() {
	}

	public RutaRequest(Long origenId, Long destinoId, String criterio) {
		this.origenId = origenId;
		this.destinoId = destinoId;
		this.criterio = criterio;
	}

	public Long getOrigenId() {
		return origenId;
	}

	public void setOrigenId(Long origenId) {
		this.origenId = origenId;
	}

	public Long getDestinoId() {
		return destinoId;
	}

	public void setDestinoId(Long destinoId) {
		this.destinoId = destinoId;
	}

	public String getCriterio() {
		return criterio;
	}

	public void setCriterio(String criterio) {
		this.criterio = criterio;
	}
}
