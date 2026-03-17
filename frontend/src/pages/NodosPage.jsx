import { useEffect, useState } from 'react';
import PageContainer from '../components/layout/PageContainer';
import NodoForm from '../components/nodos/NodoForm';
import NodoTable from '../components/nodos/NodoTable';
import { crearNodo, eliminarNodo, listarNodos } from '../services/nodoService';

function getList(payload) {
  if (Array.isArray(payload)) {
    return payload;
  }

  if (payload && Array.isArray(payload.content)) {
    return payload.content;
  }

  return [];
}

function NodosPage() {
  const [nodos, setNodos] = useState([]);
  const [loadingList, setLoadingList] = useState(false);
  const [loadingAction, setLoadingAction] = useState(false);
  const [feedback, setFeedback] = useState(null);

  const cargarNodos = async () => {
    setLoadingList(true);

    try {
      const data = await listarNodos();
      setNodos(getList(data));
    } catch (error) {
      setFeedback({ type: 'error', text: error.message });
      setNodos([]);
    } finally {
      setLoadingList(false);
    }
  };

  useEffect(() => {
    cargarNodos();
  }, []);

  const handleCreate = async (payload) => {
    setLoadingAction(true);
    setFeedback(null);

    try {
      await crearNodo(payload);
      setFeedback({ type: 'success', text: 'Nodo creado correctamente.' });
      await cargarNodos();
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
      await eliminarNodo(id);
      setFeedback({ type: 'success', text: `Nodo ${id} eliminado.` });
      await cargarNodos();
    } catch (error) {
      setFeedback({ type: 'error', text: error.message });
    } finally {
      setLoadingAction(false);
    }
  };

  return (
    <PageContainer
      title="Gestion de Nodos"
      description="Administra los nodos disponibles en el grafo logistico."
    >
      {feedback ? (
        <p className={`message ${feedback.type === 'success' ? 'message-success' : 'message-error'}`}>
          {feedback.text}
        </p>
      ) : null}

      <section className="card">
        <h3>Crear nodo</h3>
        <NodoForm onCreate={handleCreate} loading={loadingAction} />
      </section>

      <section className="card">
        <h3>Listado de nodos</h3>
        <NodoTable nodos={nodos} onDelete={handleDelete} loading={loadingList || loadingAction} />
      </section>
    </PageContainer>
  );
}

export default NodosPage;
