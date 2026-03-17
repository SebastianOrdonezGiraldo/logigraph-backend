package com.logigraph.dto;

import com.logigraph.model.TipoNodo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CrearNodoRequest {
	@NotBlank(message = "El nombre del nodo es obligatorio")
	private String nombre;

	@NotNull(message = "El tipo del nodo es obligatorio")
	private TipoNodo tipo;

	private String direccion;

	public CrearNodoRequest() {
	}

	public CrearNodoRequest(String nombre, TipoNodo tipo, String direccion) {
		this.nombre = nombre;
		this.tipo = tipo;
		this.direccion = direccion;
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
