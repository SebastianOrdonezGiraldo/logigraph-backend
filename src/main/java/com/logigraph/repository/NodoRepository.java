package com.logigraph.repository;

import com.logigraph.model.NodoLogistico;

import java.util.List;
import java.util.Optional;

public interface NodoRepository {
	NodoLogistico save(NodoLogistico nodo);

	Optional<NodoLogistico> findById(Long id);

	List<NodoLogistico> findAll();

	void deleteById(Long id);

	boolean existsById(Long id);

	Long nextId();
}
