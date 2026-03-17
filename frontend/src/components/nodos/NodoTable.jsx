function resolveNodoId(nodo) {
  return nodo.id ?? nodo.idNodo ?? nodo.nodoId;
}

function NodoTable({ nodos, onDelete, loading }) {
  return (
    <div className="table-wrapper">
      <table>
        <thead>
          <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Tipo</th>
            <th>Direccion</th>
            <th>Accion</th>
          </tr>
        </thead>
        <tbody>
          {loading ? (
            <tr>
              <td colSpan={5}>Cargando nodos...</td>
            </tr>
          ) : nodos.length === 0 ? (
            <tr>
              <td colSpan={5}>No hay nodos registrados.</td>
            </tr>
          ) : (
            nodos.map((nodo) => {
              const id = resolveNodoId(nodo);

              return (
                <tr key={id ?? `${nodo.nombre}-${nodo.tipo}`}>
                  <td>{id ?? '-'}</td>
                  <td>{nodo.nombre || '-'}</td>
                  <td>{nodo.tipo || '-'}</td>
                  <td>{nodo.direccion || '-'}</td>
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

export default NodoTable;
