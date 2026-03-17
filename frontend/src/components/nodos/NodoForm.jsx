import { useState } from 'react';

const tiposNodo = ['BODEGA', 'CENTRO_DISTRIBUCION', 'TIENDA', 'CLIENTE'];

function NodoForm({ onCreate, loading }) {
  const [form, setForm] = useState({
    nombre: '',
    tipo: '',
    direccion: '',
  });
  const [error, setError] = useState('');

  const handleChange = (event) => {
    const { name, value } = event.target;
    setForm((prev) => ({ ...prev, [name]: value }));
  };

  const handleSubmit = async (event) => {
    event.preventDefault();
    setError('');

    if (!form.nombre.trim()) {
      setError('El nombre es obligatorio.');
      return;
    }

    if (!form.tipo) {
      setError('Debes seleccionar un tipo.');
      return;
    }

    const success = await onCreate({
      nombre: form.nombre.trim(),
      tipo: form.tipo,
      direccion: form.direccion.trim(),
    });

    if (success) {
      setForm({ nombre: '', tipo: '', direccion: '' });
    }
  };

  return (
    <form className="form-grid" onSubmit={handleSubmit}>
      <div className="field">
        <label htmlFor="nombre">Nombre</label>
        <input
          id="nombre"
          name="nombre"
          value={form.nombre}
          onChange={handleChange}
          placeholder="Ej. Bodega Norte"
        />
      </div>

      <div className="field">
        <label htmlFor="tipo">Tipo</label>
        <select id="tipo" name="tipo" value={form.tipo} onChange={handleChange}>
          <option value="">Selecciona un tipo</option>
          {tiposNodo.map((tipo) => (
            <option key={tipo} value={tipo}>
              {tipo}
            </option>
          ))}
        </select>
      </div>

      <div className="field field-full">
        <label htmlFor="direccion">Direccion</label>
        <input
          id="direccion"
          name="direccion"
          value={form.direccion}
          onChange={handleChange}
          placeholder="Ej. Calle 123 #45-67"
        />
      </div>

      {error ? <p className="message message-error field-full">{error}</p> : null}

      <div className="actions-row">
        <button className="btn" type="submit" disabled={loading}>
          {loading ? 'Guardando...' : 'Crear nodo'}
        </button>
      </div>
    </form>
  );
}

export default NodoForm;
