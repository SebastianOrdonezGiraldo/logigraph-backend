package com.logigraph.model;

public class NodoLogistico {
	private Long id;
	private String nombre;
	private TipoNodo tipo;
	private String direccion;

	public NodoLogistico() {
	}

	public NodoLogistico(Long id, String nombre, TipoNodo tipo, String direccion) {
		this.id = id;
		this.nombre = nombre;
		this.tipo = tipo;
		this.direccion = direccion;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public TipoNodo getTipo() {
		return tipo;
	}

	public void setTipo(TipoNodo tipo) {
		this.tipo = tipo;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
}
