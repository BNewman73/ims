import { useNavigate } from "react-router-dom";

function WarehouseList({ warehouses, onEdit, onDelete }) {
  const navigate = useNavigate();

  if (warehouses.length === 0) {
    return (
      <p className="no-data">No warehouses found. Create one to get started!</p>
    );
  }

  return (
    <div className="list">
      {warehouses.map((warehouse) => (
        <div key={warehouse.id} className="list-card">
          <div className="list-info">
            <h3>{warehouse.name}</h3>
            <p className="list-text">{warehouse.location}</p>
          </div>
          <div className="list-actions">
            <button
              className="btn btn-primary"
              onClick={() => navigate(`/warehouses/${warehouse.id}`)}
            >
              View Sections
            </button>
            <button
              className="btn btn-secondary"
              onClick={() => onEdit(warehouse)}
            >
              Edit
            </button>
            <button
              className="btn btn-danger"
              onClick={() => onDelete(warehouse)}
            >
              Delete
            </button>
          </div>
        </div>
      ))}
    </div>
  );
}

export default WarehouseList;
