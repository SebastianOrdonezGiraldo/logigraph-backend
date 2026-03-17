import { NavLink } from 'react-router-dom';

const links = [
  { to: '/', label: 'Inicio' },
  { to: '/nodos', label: 'Nodos' },
  { to: '/conexiones', label: 'Conexiones' },
  { to: '/grafo', label: 'Grafo' },
];

function Navbar() {
  return (
    <header className="navbar">
      <div className="navbar-inner">
        <h1 className="brand">LogiGraph</h1>
        <nav className="nav-links">
          {links.map((link) => (
            <NavLink
              key={link.to}
              to={link.to}
              end={link.to === '/'}
              className={({ isActive }) => `nav-link ${isActive ? 'active' : ''}`}
            >
              {link.label}
            </NavLink>
          ))}
        </nav>
      </div>
    </header>
  );
}

export default Navbar;
