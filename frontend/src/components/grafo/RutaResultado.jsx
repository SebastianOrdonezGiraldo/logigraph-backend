function formatRutaItem(item) {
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

function formatPesoTotal(value) {
  if (value === null || value === undefined || Number.isNaN(Number(value))) {
    return '-';
  }

  const numericValue = Number(value);
  return Number.isInteger(numericValue) ? numericValue : numericValue.toFixed(2);
}

function RutaResultado({ resultado }) {
  if (!resultado) {
    return <p className="empty-state">Sin resultado todavia.</p>;
  }

  const ruta = Array.isArray(resultado.ruta) ? resultado.ruta : [];
  const rutaTexto = ruta.length > 0 ? ruta.map(formatRutaItem).join(' -> ') : 'No se encontro una ruta';

  return (
    <div className="result-content">
      <div className="result-grid">
        <p>
          <strong>Origen ID:</strong> {resultado.origenId ?? '-'}
        </p>
        <p>
          <strong>Destino ID:</strong> {resultado.destinoId ?? '-'}
        </p>
        <p>
          <strong>Peso total:</strong> {formatPesoTotal(resultado.pesoTotal)}
        </p>
        <p>
          <strong>Criterio usado:</strong> {resultado.criterioUsado ?? '-'}
        </p>
        <p>
          <strong>Cantidad saltos:</strong> {resultado.cantidadSaltos ?? '-'}
        </p>
        <p className="field-full">
          <strong>Ruta:</strong> <span className="mono">{rutaTexto}</span>
        </p>
      </div>
    </div>
  );
}

export default RutaResultado;
