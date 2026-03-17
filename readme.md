# LogiGraph Backend

API REST para gestionar nodos logisticos, conexiones entre nodos y consultas de grafo (BFS, DFS, existencia de ruta y ruta mas corta por criterio).

## Requisitos

- Java 23
- Maven Wrapper (incluido en el repo)

## Ejecutar el proyecto

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Linux/Mac:

```bash
./mvnw spring-boot:run
```

La API inicia en `http://localhost:8080`.

## Datos demo al iniciar

Si los repositorios en memoria estan vacios, al arrancar se cargan automaticamente:

- 4 nodos: Bodega Central, Centro Norte, Tienda Sur, Cliente A
- 4 conexiones entre esos nodos

## Tipos de nodo soportados

- `BODEGA`
- `CENTRO_DISTRIBUCION`
- `TIENDA`
- `CLIENTE`

## Endpoints principales

### Nodos (`/api/nodos`)

- `POST /api/nodos`
- `GET /api/nodos`
- `GET /api/nodos/{id}`
- `DELETE /api/nodos/{id}`

Ejemplo `POST /api/nodos`:

```json
{
  "nombre": "Tienda Norte",
  "tipo": "TIENDA",
  "direccion": "Avenida 10"
}
```

### Conexiones (`/api/conexiones`)

- `POST /api/conexiones`
- `GET /api/conexiones`
- `GET /api/conexiones/{id}`
- `DELETE /api/conexiones/{id}`

Ejemplo `POST /api/conexiones`:

```json
{
  "origenId": 1,
  "destinoId": 2,
  "distancia": 12.0,
  "tiempo": 25.0,
  "costo": 8.0
}
```

### Operaciones de grafo (`/api/grafo`)

- `GET /api/grafo/vecinos/{id}`
- `GET /api/grafo/existe-ruta?origenId={id}&destinoId={id}`
- `GET /api/grafo/bfs/{id}`
- `GET /api/grafo/dfs/{id}`
- `GET /api/grafo/ruta-corta?origenId={id}&destinoId={id}&criterio={DISTANCIA|TIEMPO|COSTO}`

Si `criterio` no se envia, se usa `DISTANCIA`.

## Errores y validaciones

Las respuestas de error incluyen:

- `timestamp`
- `status`
- `error`
- `message`

## CORS

Se permiten solicitudes desde:

- `http://localhost:*`
- `http://127.0.0.1:*`

## Pruebas

```powershell
.\mvnw.cmd test
```
