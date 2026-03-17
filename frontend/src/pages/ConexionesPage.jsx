import { useEffect, useState } from 'react';
import PageContainer from '../components/layout/PageContainer';
import ConexionForm from '../components/conexiones/ConexionForm';
import ConexionTable from '../components/conexiones/ConexionTable';
import { crearConexion, eliminarConexion, listarConexiones } from '../services/conexionService';

function getList(payload) {
  if (Array.isArray(payload)) {
    return payload;
  }

  if (payload && Array.isArray(payload.content)) {
    return payload.content;
  }

  return [];
}

function ConexionesPage() {
  const [conexiones, setConexiones] = useState([]);
  const [loadingList, setLoadingList] = useState(false);
  const [loadingAction, setLoadingAction] = useState(false);
  const [feedback, setFeedback] = useState(null);

  const cargarConexiones = async () => {
    setLoadingList(true);

    try {
      const data = await listarConexiones();
      setConexiones(getList(data));
    } catch (error) {
      setConexiones([]);
      setFeedback({ type: 'error', text: error.message });
    } finally {
      setLoadingList(false);
    }
  };

  useEffect(() => {
    cargarConexiones();
  }, []);

  const handleCreate = async (payload) => {
    setLoadingAction(true);
    setFeedback(null);

    try {
      await crearConexion(payload);
      setFeedback({ type: 'success', text: 'Conexion creada correctamente.' });
      await cargarConexiones();
      return true;
    } catch (error) {
      setFeedback({ type: 'error', text: error.message });
      return false;
    } finally {
      setLoadingAction(false);
    }
  };

  const handleDelete = async (id) => {
    if (id === null || id === undefined) {
      return;
    }

    setLoadingAction(true);
    setFeedback(null);

    try {
      await eliminarConexion(id);
      setFeedback({ type: 'success', text: `Conexion ${id} eliminada.` });
      await cargarConexiones();
    } catch (error) {
      setFeedback({ type: 'error', text: error.message });
    } finally {
      setLoadingAction(false);
    }
  };

  return (
    <PageContainer
      title="Gestion de Conexiones"
      description="Administra las conexiones entre nodos y sus pesos."
    >
      {feedback ? (
        <p className={`message ${feedback.type === 'success' ? 'message-success' : 'message-error'}`}>
          {feedback.text}
        </p>
      ) : null}

      <section className="card">
        <h3>Crear conexion</h3>
        <ConexionForm onCreate={handleCreate} loading={loadingAction} />
      </section>

      <section className="card">
        <h3>Listado de conexiones</h3>
        <ConexionTable
          conexiones={conexiones}
          onDelete={handleDelete}
          loading={loadingList || loadingAction}
        />
      </section>
    </PageContainer>
  );
}

export default ConexionesPage;
