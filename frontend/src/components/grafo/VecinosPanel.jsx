import { useState } from 'react';

function formatVecino(vecino) {
  if (vecino === null || vecino === undefined) {
    return '-';
  }

  if (typeof vecino === 'object') {
    const id = vecino.id ?? vecino.idNodo ?? vecino.nodoId ?? '?';
    const nombre = vecino.nombre ? `${vecino.nombre} ` : '';
    return `${nombre}(ID: ${id})`;
  }

  return String(vecino);
}

function normalizeVecinos(resultado) {
  if (Array.isArray(resultado)) {
    return resultado;
  }

  if (resultado && Array.isArray(resultado.vecinos)) {
    return resultado.vecinos;
  }

  return [];
}

function VecinosPanel({ onSearch, resultado, loading, error }) {
  const [nodoId, setNodoId] = useState('');
  const [validationError, setValidationError] = useState('');
  const [hasSearched, setHasSearched] = useState(false);

  const handleSubmit = async (event) => {
    event.preventDefault();
    setValidationError('');

    if (!nodoId) {
      setValidationError('El ID del nodo es obligatorio.');
      return;
    }

    setHasSearched(true);
    await onSearch(Number(nodoId));
  };

  const vecinos = normalizeVecinos(resultado);
  const shouldShowResult = hasSearched && !loading && !error;

  return (
    <>
      <form className="form-grid" onSubmit={handleSubmit}>
        <div className="field">
          <label htmlFor="vecinosNodoId">ID del nodo</label>
          <input
            id="vecinosNodoId"
            type="number"
            min="1"
            value={nodoId}
            onChange={(event) => setNodoId(event.target.value)}
            placeholder="Ej. 1"
          />
        </div>
        <div className="actions-row">
          <button className="btn" type="submit" disabled={loading}>
            {loading ? 'Consultando...' : 'Consultar vecinos'}
          </button>
        </div>
      </form>

      {validationError ? <p className="message message-error">{validationError}</p> : null}
      {error ? <p className="message message-error">{error}</p> : null}
      {loading ? <p className="message message-info">Consultando vecinos...</p> : null}

      {shouldShowResult ? (
        vecinos.length > 0 ? (
          <div className="result-panel">
            <p className="message message-success">Consulta completada.</p>
            <ul className="result-list">
              {vecinos.map((vecino, index) => (
                <li key={`${formatVecino(vecino)}-${index}`}>{formatVecino(vecino)}</li>
              ))}
            </ul>
          </div>
        ) : (
          <p className="empty-state">Sin vecinos</p>
        )
      ) : null}
    </>
  );
}

export default VecinosPanel;
