package com.logigraph.repository;

import com.logigraph.model.NodoLogistico;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class NodoRepositoryMemoria implements NodoRepository {
	private final Map<Long, NodoLogistico> nodos = new LinkedHashMap<>();
	private final AtomicLong secuencia = new AtomicLong(1);

	@Override
	public synchronized NodoLogistico save(NodoLogistico nodo) {
		if (nodo == null) {
			throw new IllegalArgumentException("El nodo no puede ser null");
		}

		if (nodo.getId() == null) {
			nodo.setId(nextId());
		} else {
			sincronizarSecuencia(nodo.getId());
		}

		nodos.put(nodo.getId(), nodo);
		return nodo;
	}

	@Override
	public synchronized Optional<NodoLogistico> findById(Long id) {
		return Optional.ofNullable(nodos.get(id));
	}

	@Override
	public synchronized List<NodoLogistico> findAll() {
		return new ArrayList<>(nodos.values());
	}

	@Override
	public synchronized void deleteById(Long id) {
		nodos.remove(id);
	}

	@Override
	public synchronized boolean existsById(Long id) {
		return id != null && nodos.containsKey(id);
	}

	@Override
	public synchronized Long nextId() {
		return secuencia.getAndIncrement();
	}

	private void sincronizarSecuencia(Long id) {
		secuencia.updateAndGet(actual -> actual <= id ? id + 1 : actual);
	}
}
