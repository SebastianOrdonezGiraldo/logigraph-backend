package com.logigraph.graph;

public class Arista {
	private Long destinoId;
	private double distancia;
	private double tiempo;
	private double costo;

	public Arista() {
	}

	public Arista(Long destinoId, double distancia, double tiempo, double costo) {
		this.destinoId = destinoId;
		this.distancia = distancia;
		this.tiempo = tiempo;
		this.costo = costo;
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
