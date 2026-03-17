import { useState } from 'react';

function parseResultado(resultado) {
  if (!resultado) {
    return null;
  }

  if (typeof resultado.existeRuta === 'boolean') {
    return resultado;
  }

  if (typeof resultado === 'boolean') {
    return { existeRuta: resultado };
  }

  return null;
}

function ExisteRutaForm({ onSubmit, resultado, loading, error }) {
  const [origenId, setOrigenId] = useState('');
  const [destinoId, setDestinoId] = useState('');
  const [validationError, setValidationError] = useState('');
  const [hasSubmitted, setHasSubmitted] = useState(false);

  const handleSubmit = async (event) => {
    event.preventDefault();
    setValidationError('');

    if (!origenId || !destinoId) {
      setValidationError('Origen y destino son obligatorios.');
      return;
    }

    setHasSubmitted(true);
    await onSubmit(Number(origenId), Number(destinoId));
  };

  const data = parseResultado(resultado);
  const shouldShowResult = hasSubmitted && !loading && !error && data;

  return (
    <>
      <form className="form-grid" onSubmit={handleSubmit}>
        <div className="field">
          <label htmlFor="rutaOrigenId">Origen ID</label>
          <input
            id="rutaOrigenId"
            type="number"
            min="1"
            value={origenId}
            onChange={(event) => setOrigenId(event.target.value)}
            placeholder="Ej. 1"
          />
        </div>

        <div className="field">
          <label htmlFor="rutaDestinoId">Destino ID</label>
          <input
            id="rutaDestinoId"
            type="number"
            min="1"
            value={destinoId}
            onChange={(event) => setDestinoId(event.target.value)}
            placeholder="Ej. 2"
          />
        </div>

        <div className="actions-row">
          <button className="btn" type="submit" disabled={loading}>
            {loading ? 'Verificando...' : 'Verificar ruta'}
          </button>
        </div>
      </form>

      {validationError ? <p className="message message-error">{validationError}</p> : null}
      {error ? <p className="message message-error">{error}</p> : null}
      {loading ? <p className="message message-info">Verificando ruta...</p> : null}

      {shouldShowResult ? (
        <div className="result-panel">
          <p className={`message ${data.existeRuta ? 'message-success' : 'message-info'}`}>
            {data.existeRuta ? 'Si existe ruta' : 'No existe ruta'}
          </p>
          <p className="result-inline">
            <strong>Origen:</strong> {data.origenId ?? origenId} | <strong>Destino:</strong>{' '}
            {data.destinoId ?? destinoId}
          </p>
        </div>
      ) : hasSubmitted && !loading && !error ? (
        <p className="empty-state">Sin datos para mostrar.</p>
      ) : null}
    </>
  );
}

export default ExisteRutaForm;
