package com.logigraph.graph;

import java.util.ArrayList;
import java.util.List;

public class ResultadoRuta {
	private List<Long> ruta;
	private double pesoTotal;
	private int cantidadSaltos;

	public ResultadoRuta() {
		this.ruta = new ArrayList<>();
	}

	public ResultadoRuta(List<Long> ruta, double pesoTotal, int cantidadSaltos) {
		this.ruta = ruta;
		this.pesoTotal = pesoTotal;
		this.cantidadSaltos = cantidadSaltos;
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

	public int getCantidadSaltos() {
		return cantidadSaltos;
	}

	public void setCantidadSaltos(int cantidadSaltos) {
		this.cantidadSaltos = cantidadSaltos;
	}
}
