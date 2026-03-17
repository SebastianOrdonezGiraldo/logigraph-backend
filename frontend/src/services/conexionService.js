import { apiDelete, apiGet, apiPost } from './api';

export function listarConexiones() {
  return apiGet('/conexiones');
}

export function crearConexion(payload) {
  return apiPost('/conexiones', payload);
}

export function eliminarConexion(id) {
  return apiDelete(`/conexiones/${id}`);
}

export function obtenerConexion(id) {
  return apiGet(`/conexiones/${id}`);
}
