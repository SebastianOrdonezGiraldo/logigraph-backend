function formatRecorridoItem(item) {
  if (item === null || item === undefined) {
    return '-';
  }

  if (typeof item === 'object') {
    return item.nombre
      ? `${item.nombre} (${item.id ?? item.idNodo ?? '?'})`
      : item.id ?? item.idNodo ?? '-';
  }

  return String(item);
}

function RecorridoResultado({ resultado }) {
  if (!resultado) {
    return <p className="empty-state">Sin resultado todavia.</p>;
  }

  const recorrido = Array.isArray(resultado.recorrido) ? resultado.recorrido : [];
  const recorridoTexto =
    recorrido.length > 0 ? recorrido.map(formatRecorridoItem).join(' -> ') : 'Sin recorrido';

  return (
    <div className="result-content">
      <div className="result-grid">
        <p>
          <strong>Nodo inicio:</strong> {resultado.nodoInicio ?? '-'}
        </p>
        <p>
          <strong>Total visitados:</strong> {resultado.totalVisitados ?? recorrido.length}
        </p>
        <p className="field-full">
          <strong>Recorrido:</strong> <span className="mono">{recorridoTexto}</span>
        </p>
      </div>
    </div>
  );
}

export default RecorridoResultado;
