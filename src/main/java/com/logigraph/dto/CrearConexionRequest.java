package com.logigraph.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class CrearConexionRequest {
	@NotNull(message = "El origenId es obligatorio")
	private Long origenId;

	@NotNull(message = "El destinoId es obligatorio")
	private Long destinoId;

	@PositiveOrZero(message = "La distancia debe ser mayor o igual a 0")
	private double distancia;

	@PositiveOrZero(message = "El tiempo debe ser mayor o igual a 0")
	private double tiempo;

	@PositiveOrZero(message = "El costo debe ser mayor o igual a 0")
	private double costo;

	public CrearConexionRequest() {
	}

	public CrearConexionRequest(Long origenId, Long destinoId, double distancia, double tiempo, double costo) {
		this.origenId = origenId;
		this.destinoId = destinoId;
		this.distancia = distancia;
		this.tiempo = tiempo;
		this.costo = costo;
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
