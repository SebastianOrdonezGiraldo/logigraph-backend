export const BASE_URL = 'http://localhost:8080/api';

async function request(path, options = {}) {
  const requestOptions = {
    method: options.method || 'GET',
    headers: {
      'Content-Type': 'application/json',
      ...(options.headers || {}),
    },
  };

  if (options.body !== undefined) {
    requestOptions.body = JSON.stringify(options.body);
  }

  const response = await fetch(`${BASE_URL}${path}`, requestOptions);
  const rawText = await response.text();
  const hasBody = rawText.trim().length > 0;
  let data = null;

  if (hasBody) {
    try {
      data = JSON.parse(rawText);
    } catch {
      data = rawText;
    }
  }

  if (!response.ok) {
    const backendMessage =
      data && typeof data === 'object'
        ? data.message || data.error || data.detalle
        : typeof data === 'string'
          ? data
          : null;

    throw new Error(backendMessage || 'Ocurrió un error en la petición');
  }

  return data;
}

export function apiGet(path) {
  return request(path, { method: 'GET' });
}

export function apiPost(path, body) {
  return request(path, { method: 'POST', body });
}

export function apiDelete(path) {
  return request(path, { method: 'DELETE' });
}
