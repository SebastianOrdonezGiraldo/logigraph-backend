package com.logigraph.dto;

public class ConexionResponse {
	private Long id;
	private Long origenId;
	private Long destinoId;
	private double distancia;
	private double tiempo;
	private double costo;

	public ConexionResponse() {
	}

	public ConexionResponse(Long id, Long origenId, Long destinoId, double distancia, double tiempo, double costo) {
		this.id = id;
		this.origenId = origenId;
		this.destinoId = destinoId;
		this.distancia = distancia;
		this.tiempo = tiempo;
		this.costo = costo;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public double getDistancia() {
		return distancia;
	}

	public void setDistancia(double distancia) {
		this.distancia = distancia;
	}

	public double getTiempo() {
		return tiempo;
	}

	public void setTiempo(double tiempo) {
		this.tiempo = tiempo;
	}

	public double getCosto() {
		return costo;
	}

	public void setCosto(double costo) {
		this.costo = costo;
	}
}
