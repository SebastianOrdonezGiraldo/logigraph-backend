import { useState } from 'react';
import RecorridoResultado from './RecorridoResultado';

function DFSForm({ onSubmit, resultado, loading, error }) {
  const [nodoId, setNodoId] = useState('');
  const [validationError, setValidationError] = useState('');
  const [hasSubmitted, setHasSubmitted] = useState(false);

  const handleSubmit = async (event) => {
    event.preventDefault();
    setValidationError('');

    if (!nodoId) {
      setValidationError('El nodo de inicio es obligatorio.');
      return;
    }

    setHasSubmitted(true);
    await onSubmit(Number(nodoId));
  };

  return (
    <>
      <form className="form-grid" onSubmit={handleSubmit}>
        <div className="field">
          <label htmlFor="dfsNodoId">Nodo inicio</label>
          <input
            id="dfsNodoId"
            type="number"
            min="1"
            value={nodoId}
            onChange={(event) => setNodoId(event.target.value)}
            placeholder="Ej. 1"
          />
        </div>
        <div className="actions-row">
          <button className="btn" type="submit" disabled={loading}>
            {loading ? 'Ejecutando...' : 'Ejecutar DFS'}
          </button>
        </div>
      </form>

      {validationError ? <p className="message message-error">{validationError}</p> : null}
      {error ? <p className="message message-error">{error}</p> : null}
      {loading ? <p className="message message-info">Procesando DFS...</p> : null}

      {hasSubmitted && !loading && !error ? (
        <div className="result-panel">
          <p className="message message-success">DFS ejecutado correctamente.</p>
          <RecorridoResultado resultado={resultado} />
        </div>
      ) : null}
    </>
  );
}

export default DFSForm;
