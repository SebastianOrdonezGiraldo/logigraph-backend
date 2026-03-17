import { useState } from 'react';

const initialState = {
  origenId: '',
  destinoId: '',
  distancia: '0',
  tiempo: '0',
  costo: '0',
};

function toNumber(value) {
  return value === '' ? 0 : Number(value);
}

function ConexionForm({ onCreate, loading }) {
  const [form, setForm] = useState(initialState);
  const [error, setError] = useState('');

  const handleChange = (event) => {
    const { name, value } = event.target;
    setForm((prev) => ({ ...prev, [name]: value }));
  };

  const handleSubmit = async (event) => {
    event.preventDefault();
    setError('');

    if (!form.origenId || !form.destinoId) {
      setError('Origen y destino son obligatorios.');
      return;
    }

    const numericValues = ['distancia', 'tiempo', 'costo'].map((key) => toNumber(form[key]));
    const hasInvalidNumbers = numericValues.some((value) => Number.isNaN(value) || value < 0);

    if (hasInvalidNumbers) {
      setError('Distancia, tiempo y costo deben ser numeros mayores o iguales a 0.');
      return;
    }

    const success = await onCreate({
      origenId: Number(form.origenId),
      destinoId: Number(form.destinoId),
      distancia: toNumber(form.distancia),
      tiempo: toNumber(form.tiempo),
      costo: toNumber(form.costo),
    });

    if (success) {
      setForm(initialState);
    }
  };

  return (
    <form className="form-grid" onSubmit={handleSubmit}>
      <div className="field">
        <label htmlFor="origenId">Origen ID</label>
        <input
          id="origenId"
          name="origenId"
          type="number"
          min="1"
          value={form.origenId}
          onChange={handleChange}
        />
      </div>

      <div className="field">
        <label htmlFor="destinoId">Destino ID</label>
        <input
          id="destinoId"
          name="destinoId"
          type="number"
          min="1"
          value={form.destinoId}
          onChange={handleChange}
        />
      </div>

      <div className="field">
        <label htmlFor="distancia">Distancia</label>
        <input
          id="distancia"
          name="distancia"
          type="number"
          min="0"
          value={form.distancia}
          onChange={handleChange}
        />
      </div>

      <div className="field">
        <label htmlFor="tiempo">Tiempo</label>
        <input
          id="tiempo"
          name="tiempo"
          type="number"
          min="0"
          value={form.tiempo}
          onChange={handleChange}
        />
      </div>

      <div className="field field-full">
        <label htmlFor="costo">Costo</label>
        <input
          id="costo"
          name="costo"
          type="number"
          min="0"
          value={form.costo}
          onChange={handleChange}
        />
      </div>

      {error ? <p className="message message-error field-full">{error}</p> : null}

      <div className="actions-row">
        <button className="btn" type="submit" disabled={loading}>
          {loading ? 'Guardando...' : 'Crear conexion'}
        </button>
      </div>
    </form>
  );
}

export default ConexionForm;
