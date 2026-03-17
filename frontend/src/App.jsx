import Navbar from './components/layout/Navbar';
import AppRouter from './router/AppRouter';

function App() {
  return (
    <div className="app-shell">
      <Navbar />
      <AppRouter />
    </div>
  );
}

export default App;
