package com.logigraph.repository;

import com.logigraph.model.Conexion;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ConexionRepositoryMemoria implements ConexionRepository {
	private final Map<Long, Conexion> conexiones = new LinkedHashMap<>();
	private final AtomicLong secuencia = new AtomicLong(1);

	@Override
	public synchronized Conexion save(Conexion conexion) {
		if (conexion == null) {
			throw new IllegalArgumentException("La conexion no puede ser null");
		}

		if (conexion.getId() == null) {
			conexion.setId(nextId());
		} else {
			sincronizarSecuencia(conexion.getId());
		}

		conexiones.put(conexion.getId(), conexion);
		return conexion;
	}

	@Override
	public synchronized Optional<Conexion> findById(Long id) {
		return Optional.ofNullable(conexiones.get(id));
	}

	@Override
	public synchronized List<Conexion> findAll() {
		return new ArrayList<>(conexiones.values());
	}

	@Override
	public synchronized void deleteById(Long id) {
		conexiones.remove(id);
	}

	@Override
	public synchronized boolean existsById(Long id) {
		return id != null && conexiones.containsKey(id);
	}

	@Override
	public synchronized Long nextId() {
		return secuencia.getAndIncrement();
	}

	@Override
	public synchronized List<Conexion> findByOrigenId(Long origenId) {
		List<Conexion> resultado = new ArrayList<>();
		for (Conexion conexion : conexiones.values()) {
			if (Objects.equals(origenId, conexion.getOrigenId())) {
				resultado.add(conexion);
			}
		}
		return resultado;
	}

	@Override
	public synchronized List<Conexion> findByNodoId(Long nodoId) {
		List<Conexion> resultado = new ArrayList<>();
		for (Conexion conexion : conexiones.values()) {
			boolean esOrigen = Objects.equals(nodoId, conexion.getOrigenId());
			boolean esDestino = Objects.equals(nodoId, conexion.getDestinoId());
			if (esOrigen || esDestino) {
				resultado.add(conexion);
			}
		}
		return resultado;
	}

	private void sincronizarSecuencia(Long id) {
		secuencia.updateAndGet(actual -> actual <= id ? id + 1 : actual);
	}
}
