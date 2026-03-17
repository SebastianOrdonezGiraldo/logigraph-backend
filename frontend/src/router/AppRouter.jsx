import { Navigate, Route, Routes } from 'react-router-dom';
import DashboardPage from '../pages/DashboardPage';
import NodosPage from '../pages/NodosPage';
import ConexionesPage from '../pages/ConexionesPage';
import GrafoPage from '../pages/GrafoPage';

function AppRouter() {
  return (
    <main className="main-content">
      <Routes>
        <Route path="/" element={<DashboardPage />} />
        <Route path="/nodos" element={<NodosPage />} />
        <Route path="/conexiones" element={<ConexionesPage />} />
        <Route path="/grafo" element={<GrafoPage />} />
        <Route path="*" element={<Navigate to="/" replace />} />
      </Routes>
    </main>
  );
}

export default AppRouter;
