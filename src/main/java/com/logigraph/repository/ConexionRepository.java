package com.logigraph.repository;

import com.logigraph.model.Conexion;

import java.util.List;
import java.util.Optional;

public interface ConexionRepository {
	Conexion save(Conexion conexion);

	Optional<Conexion> findById(Long id);

	List<Conexion> findAll();

	void deleteById(Long id);

	boolean existsById(Long id);

	Long nextId();

	List<Conexion> findByOrigenId(Long origenId);

	List<Conexion> findByNodoId(Long nodoId);
}
