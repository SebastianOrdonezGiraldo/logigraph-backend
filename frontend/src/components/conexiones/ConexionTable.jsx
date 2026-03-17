function resolveConexionId(conexion) {
  return conexion.id ?? conexion.idConexion ?? conexion.conexionId;
}

function resolveNodoRef(value) {
  if (value === null || value === undefined) {
    return '-';
  }

  if (typeof value === 'object') {
    return value.id ?? value.idNodo ?? value.nodoId ?? value.nombre ?? '-';
  }

  return value;
}

function ConexionTable({ conexiones, onDelete, loading }) {
  return (
    <div className="table-wrapper">
      <table>
        <thead>
          <tr>
            <th>ID</th>
            <th>Origen</th>
            <th>Destino</th>
            <th>Distancia</th>
            <th>Tiempo</th>
            <th>Costo</th>
            <th>Accion</th>
          </tr>
        </thead>
        <tbody>
          {loading ? (
            <tr>
              <td colSpan={7}>Cargando conexiones...</td>
            </tr>
          ) : conexiones.length === 0 ? (
            <tr>
              <td colSpan={7}>No hay conexiones registradas.</td>
            </tr>
          ) : (
            conexiones.map((conexion) => {
              const id = resolveConexionId(conexion);
              const origen = resolveNodoRef(conexion.origenId ?? conexion.origen);
              const destino = resolveNodoRef(conexion.destinoId ?? conexion.destino);

              return (
                <tr key={id ?? `${origen}-${destino}`}>
                  <td>{id ?? '-'}</td>
                  <td>{origen}</td>
                  <td>{destino}</td>
                  <td>{conexion.distancia ?? '-'}</td>
                  <td>{conexion.tiempo ?? '-'}</td>
                  <td>{conexion.costo ?? '-'}</td>
                  <td>
                    <button
                      type="button"
                      className="btn btn-danger"
                      onClick={() => onDelete(id)}
                      disabled={id === null || id === undefined}
                    >
                      Eliminar
                    </button>
                  </td>
                </tr>
              );
            })
          )}
        </tbody>
      </table>
    </div>
  );
}

export default ConexionTable;
