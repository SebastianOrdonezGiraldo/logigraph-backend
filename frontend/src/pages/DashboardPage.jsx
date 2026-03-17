import { Link } from 'react-router-dom';
import PageContainer from '../components/layout/PageContainer';

const accesos = [
  {
    to: '/nodos',
    title: 'Gestion de Nodos',
    description: 'Crea, lista y elimina nodos de la red logistica.',
  },
  {
    to: '/conexiones',
    title: 'Gestion de Conexiones',
    description: 'Registra y administra conexiones entre nodos.',
  },
  {
    to: '/grafo',
    title: 'Consultas del Grafo',
    description: 'Ejecuta BFS, DFS, validaciones de ruta y ruta corta.',
  },
];

function DashboardPage() {
  return (
    <PageContainer
      title="LogiGraph"
      description="Frontend academico para administrar nodos, conexiones y consultas de rutas sobre un grafo logistico."
    >
      <section className="dashboard-grid">
        {accesos.map((acceso) => (
          <article key={acceso.to} className="dashboard-card">
            <h3>{acceso.title}</h3>
            <p>{acceso.description}</p>
            <Link to={acceso.to} className="btn-link">
              Ir a la seccion
            </Link>
          </article>
        ))}
      </section>
    </PageContainer>
  );
}

export default DashboardPage;
