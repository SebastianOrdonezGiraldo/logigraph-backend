import { apiDelete, apiGet, apiPost } from './api';

export function listarNodos() {
  return apiGet('/nodos');
}

export function crearNodo(payload) {
  return apiPost('/nodos', payload);
}

export function eliminarNodo(id) {
  return apiDelete(`/nodos/${id}`);
}

export function obtenerNodo(id) {
  return apiGet(`/nodos/${id}`);
}
