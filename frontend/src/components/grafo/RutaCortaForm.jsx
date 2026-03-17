import { useState } from 'react';
import RutaResultado from './RutaResultado';

function RutaCortaForm({ onSubmit, resultado, loading, error }) {
  const [form, setForm] = useState({
    origenId: '',
    destinoId: '',
    criterio: 'DISTANCIA',
  });
  const [validationError, setValidationError] = useState('');
  const [hasSubmitted, setHasSubmitted] = useState(false);

  const handleChange = (event) => {
    const { name, value } = event.target;
    setForm((prev) => ({ ...prev, [name]: value }));
  };

  const handleSubmit = async (event) => {
    event.preventDefault();
    setValidationError('');

    if (!form.origenId) {
      setValidationError('El origen es obligatorio.');
      return;
    }

    if (!form.destinoId) {
      setValidationError('El destino es obligatorio.');
      return;
    }

    if (!form.criterio) {
      setValidationError('El criterio es obligatorio.');
      return;
    }

    setHasSubmitted(true);
    await onSubmit(Number(form.origenId), Number(form.destinoId), form.criterio);
  };

  return (
    <>
      <form className="form-grid" onSubmit={handleSubmit}>
        <div className="field">
          <label htmlFor="rutaCortaOrigenId">Origen ID</label>
          <input
            id="rutaCortaOrigenId"
            name="origenId"
            type="number"
            min="1"
            value={form.origenId}
            onChange={handleChange}
            placeholder="Ej. 1"
          />
        </div>

        <div className="field">
          <label htmlFor="rutaCortaDestinoId">Destino ID</label>
          <input
            id="rutaCortaDestinoId"
            name="destinoId"
            type="number"
            min="1"
            value={form.destinoId}
            onChange={handleChange}
            placeholder="Ej. 4"
          />
        </div>

        <div className="field field-full">
          <label htmlFor="criterioRuta">Criterio</label>
          <select id="criterioRuta" name="criterio" value={form.criterio} onChange={handleChange}>
            <option value="DISTANCIA">DISTANCIA</option>
            <option value="TIEMPO">TIEMPO</option>
            <option value="COSTO">COSTO</option>
          </select>
        </div>

        <div className="actions-row">
          <button className="btn" type="submit" disabled={loading}>
            {loading ? 'Calculando...' : 'Calcular ruta'}
          </button>
        </div>
      </form>

      {validationError ? <p className="message message-error">{validationError}</p> : null}
      {error ? <p className="message message-error">{error}</p> : null}
      {loading ? <p className="message message-info">Calculando ruta...</p> : null}

      {hasSubmitted && !loading && !error ? (
        <div className="result-panel">
          <p className="message message-success">Ruta calculada correctamente.</p>
          <RutaResultado resultado={resultado} />
        </div>
      ) : null}
    </>
  );
}

export default RutaCortaForm;
