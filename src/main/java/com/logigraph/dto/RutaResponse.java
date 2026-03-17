package com.logigraph.dto;

import java.util.ArrayList;
import java.util.List;

public class RutaResponse {
	private Long origenId;
	private Long destinoId;
	private List<Long> ruta;
	private double pesoTotal;
	private String criterioUsado;
	private int cantidadSaltos;

	public RutaResponse() {
		this.ruta = new ArrayList<>();
	}

	public RutaResponse(Long origenId, Long destinoId, List<Long> ruta, double pesoTotal, String criterioUsado,
						int cantidadSaltos) {
		this.origenId = origenId;
		this.destinoId = destinoId;
		this.ruta = ruta;
		this.pesoTotal = pesoTotal;
		this.criterioUsado = criterioUsado;
		this.cantidadSaltos = cantidadSaltos;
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

	public List<Long> getRuta() {
		return ruta;
	}

	public void setRuta(List<Long> ruta) {
		this.ruta = ruta;
	}

	public double getPesoTotal() {
		return pesoTotal;
	}

	public void setPesoTotal(double pesoTotal) {
		this.pesoTotal = pesoTotal;
	}

	public String getCriterioUsado() {
		return criterioUsado;
	}

	public void setCriterioUsado(String criterioUsado) {
		this.criterioUsado = criterioUsado;
	}

	public int getCantidadSaltos() {
		return cantidadSaltos;
	}

	public void setCantidadSaltos(int cantidadSaltos) {
		this.cantidadSaltos = cantidadSaltos;
	}
}
