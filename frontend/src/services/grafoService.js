import { apiGet } from './api';

export function obtenerVecinos(id) {
  return apiGet(`/grafo/vecinos/${id}`);
}

export function existeRuta(origenId, destinoId) {
  return apiGet(
    `/grafo/existe-ruta?origenId=${encodeURIComponent(origenId)}&destinoId=${encodeURIComponent(destinoId)}`,
  );
}

export function bfs(id) {
  return apiGet(`/grafo/bfs/${id}`);
}

export function dfs(id) {
  return apiGet(`/grafo/dfs/${id}`);
}

export function rutaCorta(origenId, destinoId, criterio) {
  return apiGet(
    `/grafo/ruta-corta?origenId=${encodeURIComponent(origenId)}&destinoId=${encodeURIComponent(destinoId)}&criterio=${encodeURIComponent(criterio)}`,
  );
}
