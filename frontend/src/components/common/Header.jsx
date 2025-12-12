import { Link } from "react-router-dom";
import "./Header.css";

function Header() {
  return (
    <header className="header">
      <div className="header-content">
        <h1>Inventory Management System</h1>
        <nav className="nav">
          <Link to="/warehouses" className="nav-link">
            Warehouses
          </Link>
          <Link to="/items" className="nav-link">
            Items
          </Link>
          <Link to="/inventory" className="nav-link">
            Inventory
          </Link>
        </nav>
      </div>
    </header>
  );
}

export default Header;
