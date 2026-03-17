import { useState } from 'react';
import BFSForm from '../components/grafo/BFSForm';
import DFSForm from '../components/grafo/DFSForm';
import ExisteRutaForm from '../components/grafo/ExisteRutaForm';
import RutaCortaForm from '../components/grafo/RutaCortaForm';
import VecinosPanel from '../components/grafo/VecinosPanel';
import PageContainer from '../components/layout/PageContainer';
import { bfs, dfs, existeRuta, obtenerVecinos, rutaCorta } from '../services/grafoService';

function GrafoPage() {
  const [vecinosResultado, setVecinosResultado] = useState(null);
  const [vecinosLoading, setVecinosLoading] = useState(false);
  const [vecinosError, setVecinosError] = useState('');

  const [existeRutaResultado, setExisteRutaResultado] = useState(null);
  const [existeRutaLoading, setExisteRutaLoading] = useState(false);
  const [existeRutaError, setExisteRutaError] = useState('');

  const [bfsResultado, setBfsResultado] = useState(null);
  const [bfsLoading, setBfsLoading] = useState(false);
  const [bfsError, setBfsError] = useState('');

  const [dfsResultado, setDfsResultado] = useState(null);
  const [dfsLoading, setDfsLoading] = useState(false);
  const [dfsError, setDfsError] = useState('');

  const [rutaCortaResultado, setRutaCortaResultado] = useState(null);
  const [rutaCortaLoading, setRutaCortaLoading] = useState(false);
  const [rutaCortaError, setRutaCortaError] = useState('');

  const handleVecinos = async (id) => {
    setVecinosError('');
    setVecinosLoading(true);

    try {
      const data = await obtenerVecinos(id);
      setVecinosResultado(Array.isArray(data) ? data : []);
    } catch (error) {
      setVecinosResultado(null);
      setVecinosError(error.message || 'No fue posible consultar los vecinos.');
    } finally {
      setVecinosLoading(false);
    }
  };

  const handleExisteRuta = async (origenId, destinoId) => {
    setExisteRutaError('');
    setExisteRutaLoading(true);

    try {
      const data = await existeRuta(origenId, destinoId);
      setExisteRutaResultado(data);
    } catch (error) {
      setExisteRutaResultado(null);
      setExisteRutaError(error.message || 'No fue posible verificar la ruta.');
    } finally {
      setExisteRutaLoading(false);
    }
  };

  const handleBfs = async (id) => {
    setBfsError('');
    setBfsLoading(true);

    try {
      const data = await bfs(id);
      setBfsResultado(data);
    } catch (error) {
      setBfsResultado(null);
      setBfsError(error.message || 'No fue posible ejecutar BFS.');
    } finally {
      setBfsLoading(false);
    }
  };

  const handleDfs = async (id) => {
    setDfsError('');
    setDfsLoading(true);

    try {
      const data = await dfs(id);
      setDfsResultado(data);
    } catch (error) {
      setDfsResultado(null);
      setDfsError(error.message || 'No fue posible ejecutar DFS.');
    } finally {
      setDfsLoading(false);
    }
  };

  const handleRutaCorta = async (origenId, destinoId, criterio) => {
    setRutaCortaError('');
    setRutaCortaLoading(true);

    try {
      const data = await rutaCorta(origenId, destinoId, criterio);
      setRutaCortaResultado(data);
    } catch (error) {
      setRutaCortaResultado(null);
      setRutaCortaError(error.message || 'No fue posible calcular la ruta mas corta.');
    } finally {
      setRutaCortaLoading(false);
    }
  };

  return (
    <PageContainer
      title="Consultas del Grafo"
      description="Ejecuta consultas academicas del grafo logistico y visualiza resultados en tiempo real."
    >
      <div className="grafo-grid">
        <section className="card grafo-card">
          <h3>Vecinos de un nodo</h3>
          <p className="card-description">Consulta los nodos conectados directamente al nodo indicado.</p>
          <VecinosPanel
            onSearch={handleVecinos}
            resultado={vecinosResultado}
            loading={vecinosLoading}
            error={vecinosError}
          />
        </section>

        <section className="card grafo-card">
          <h3>Verificar existencia de ruta</h3>
          <p className="card-description">Valida si existe al menos un camino entre origen y destino.</p>
          <ExisteRutaForm
            onSubmit={handleExisteRuta}
            resultado={existeRutaResultado}
            loading={existeRutaLoading}
            error={existeRutaError}
          />
        </section>

        <section className="card grafo-card">
          <h3>Recorrido BFS</h3>
          <p className="card-description">Ejecuta busqueda en amplitud desde un nodo de inicio.</p>
          <BFSForm onSubmit={handleBfs} resultado={bfsResultado} loading={bfsLoading} error={bfsError} />
        </section>

        <section className="card grafo-card">
          <h3>Recorrido DFS</h3>
          <p className="card-description">Ejecuta busqueda en profundidad desde un nodo de inicio.</p>
          <DFSForm onSubmit={handleDfs} resultado={dfsResultado} loading={dfsLoading} error={dfsError} />
        </section>

        <section className="card grafo-card grafo-card-full">
          <h3>Ruta mas corta</h3>
          <p className="card-description">
            Calcula la ruta optima entre dos nodos usando DISTANCIA, TIEMPO o COSTO.
          </p>
          <RutaCortaForm
            onSubmit={handleRutaCorta}
            resultado={rutaCortaResultado}
            loading={rutaCortaLoading}
            error={rutaCortaError}
          />
        </section>
      </div>
      <section className="card">
        <h3>Notas de uso</h3>
        <p className="empty-state">
          Si una consulta devuelve error, valida que los IDs existan en nodos y que haya conexiones cargadas.
        </p>
      </section>
    </PageContainer>
  );
}

export default GrafoPage;
