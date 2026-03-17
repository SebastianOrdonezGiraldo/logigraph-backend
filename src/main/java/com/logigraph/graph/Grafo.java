package com.logigraph.graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class Grafo {
	private final Map<Long, List<Arista>> adyacencia;

	public Grafo() {
		this.adyacencia = new LinkedHashMap<>();
	}

	public void agregarNodo(Long id) {
		if (id == null) {
			return;
		}
		this.adyacencia.putIfAbsent(id, new ArrayList<>());
	}

	public void eliminarNodo(Long id) {
		if (id == null) {
			return;
		}

		this.adyacencia.remove(id);
		for (List<Arista> aristas : this.adyacencia.values()) {
			aristas.removeIf(arista -> arista != null && id.equals(arista.getDestinoId()));
		}
	}

	public void agregarConexion(Long origenId, Arista arista) {
		if (origenId == null || arista == null) {
			return;
		}

		agregarNodo(origenId);
		if (arista.getDestinoId() != null) {
			agregarNodo(arista.getDestinoId());
		}
		this.adyacencia.get(origenId).add(arista);
	}

	public void eliminarConexion(Long origenId, Long destinoId) {
		if (origenId == null || destinoId == null) {
			return;
		}

		List<Arista> aristas = this.adyacencia.get(origenId);
		if (aristas == null) {
			return;
		}

		aristas.removeIf(arista -> arista != null && destinoId.equals(arista.getDestinoId()));
	}

	public List<Long> obtenerVecinos(Long id) {
		if (id == null || !this.adyacencia.containsKey(id)) {
			return new ArrayList<>();
		}

		Set<Long> vecinos = new LinkedHashSet<>();
		List<Arista> aristas = this.adyacencia.getOrDefault(id, Collections.emptyList());

		for (Arista arista : aristas) {
			if (arista == null || arista.getDestinoId() == null) {
				continue;
			}
			if (this.adyacencia.containsKey(arista.getDestinoId())) {
				vecinos.add(arista.getDestinoId());
			}
		}
		return new ArrayList<>(vecinos);
	}

	public boolean existeRuta(Long origenId, Long destinoId) {
		if (origenId == null || destinoId == null || !this.adyacencia.containsKey(origenId)
				|| !this.adyacencia.containsKey(destinoId)) {
			return false;
		}

		return bfs(origenId).contains(destinoId);
	}

	public List<Long> bfs(Long origenId) {
		List<Long> recorrido = new ArrayList<>();
		if (origenId == null || !this.adyacencia.containsKey(origenId)) {
			return recorrido;
		}

		Set<Long> visitados = new LinkedHashSet<>();
		Deque<Long> cola = new ArrayDeque<>();
		visitados.add(origenId);
		cola.add(origenId);

		while (!cola.isEmpty()) {
			Long actual = cola.removeFirst();
			recorrido.add(actual);

			for (Long vecino : obtenerVecinos(actual)) {
				if (visitados.add(vecino)) {
					cola.addLast(vecino);
				}
			}
		}

		return recorrido;
	}

	public List<Long> dfs(Long origenId) {
		List<Long> recorrido = new ArrayList<>();
		if (origenId == null || !this.adyacencia.containsKey(origenId)) {
			return recorrido;
		}

		Set<Long> visitados = new LinkedHashSet<>();
		Deque<Long> pila = new ArrayDeque<>();
		pila.push(origenId);

		while (!pila.isEmpty()) {
			Long actual = pila.pop();
			if (!visitados.add(actual)) {
				continue;
			}

			recorrido.add(actual);
			List<Long> vecinos = obtenerVecinos(actual);
			for (int i = vecinos.size() - 1; i >= 0; i--) {
				Long vecino = vecinos.get(i);
				if (!visitados.contains(vecino)) {
					pila.push(vecino);
				}
			}
		}

		return recorrido;
	}

	public ResultadoRuta dijkstra(Long origenId, Long destinoId, CriterioPeso criterio) {
		if (origenId == null || destinoId == null || criterio == null) {
			return resultadoVacio();
		}

		if (!this.adyacencia.containsKey(origenId) || !this.adyacencia.containsKey(destinoId)) {
			return resultadoVacio();
		}

		if (origenId.equals(destinoId)) {
			List<Long> ruta = new ArrayList<>();
			ruta.add(origenId);
			return new ResultadoRuta(ruta, 0.0, 0);
		}

		Map<Long, Double> distancias = new HashMap<>();
		Map<Long, Long> anteriores = new HashMap<>();

		for (Long nodoId : this.adyacencia.keySet()) {
			distancias.put(nodoId, Double.POSITIVE_INFINITY);
		}
		distancias.put(origenId, 0.0);

		PriorityQueue<NodoPeso> cola = new PriorityQueue<>(Comparator.comparingDouble(NodoPeso::peso));
		cola.add(new NodoPeso(origenId, 0.0));

		while (!cola.isEmpty()) {
			NodoPeso actual = cola.poll();
			if (actual.peso() > distancias.get(actual.id())) {
				continue;
			}
			if (actual.id().equals(destinoId)) {
				break;
			}

			List<Arista> aristas = this.adyacencia.getOrDefault(actual.id(), Collections.emptyList());
			for (Arista arista : aristas) {
				if (arista == null || arista.getDestinoId() == null) {
					continue;
				}

				Long vecino = arista.getDestinoId();
				if (!this.adyacencia.containsKey(vecino)) {
					continue;
				}

				double peso = obtenerPeso(arista, criterio);
				if (peso < 0) {
					continue;
				}

				double nuevaDistancia = actual.peso() + peso;
				if (nuevaDistancia < distancias.get(vecino)) {
					distancias.put(vecino, nuevaDistancia);
					anteriores.put(vecino, actual.id());
					cola.add(new NodoPeso(vecino, nuevaDistancia));
				}
			}
		}

		double pesoTotal = distancias.get(destinoId);
		if (Double.isInfinite(pesoTotal)) {
			return resultadoVacio();
		}

		List<Long> ruta = reconstruirRuta(origenId, destinoId, anteriores);
		if (ruta.isEmpty()) {
			return resultadoVacio();
		}

		return new ResultadoRuta(ruta, pesoTotal, Math.max(0, ruta.size() - 1));
	}

	private List<Long> reconstruirRuta(Long origenId, Long destinoId, Map<Long, Long> anteriores) {
		LinkedList<Long> ruta = new LinkedList<>();
		Long actual = destinoId;

		while (actual != null) {
			ruta.addFirst(actual);
			if (origenId.equals(actual)) {
				break;
			}
			actual = anteriores.get(actual);
		}

		if (ruta.isEmpty() || !origenId.equals(ruta.getFirst())) {
			return new ArrayList<>();
		}
		return new ArrayList<>(ruta);
	}

	private double obtenerPeso(Arista arista, CriterioPeso criterio) {
		return switch (criterio) {
			case DISTANCIA -> arista.getDistancia();
			case TIEMPO -> arista.getTiempo();
			case COSTO -> arista.getCosto();
		};
	}

	private ResultadoRuta resultadoVacio() {
		return new ResultadoRuta(new ArrayList<>(), 0.0, 0);
	}

	private record NodoPeso(Long id, double peso) {
	}
}
