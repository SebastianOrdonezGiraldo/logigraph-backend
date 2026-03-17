package com.logigraph.model;

import java.util.ArrayList;
import java.util.List;

public class RutaCalculada {
	private Long origenId;
	private Long destinoId;
	private List<Long> nodosRuta;
	private double pesoTotal;
	private String criterioUsado;
	private int cantidadSaltos;

	public RutaCalculada() {
		this.nodosRuta = new ArrayList<>();
	}

	public RutaCalculada(Long origenId, Long destinoId, List<Long> nodosRuta, double pesoTotal, String criterioUsado,
						 int cantidadSaltos) {
		this.origenId = origenId;
		this.destinoId = destinoId;
		this.nodosRuta = nodosRuta;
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

	public List<Long> getNodosRuta() {
		return nodosRuta;
	}

	public void setNodosRuta(List<Long> nodosRuta) {
		this.nodosRuta = nodosRuta;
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
