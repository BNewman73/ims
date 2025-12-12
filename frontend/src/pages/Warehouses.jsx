import { useState, useEffect } from "react";
import { warehouseApi } from "../services/api";
import WarehouseList from "../components/warehouses/WarehouseList";
import WarehouseForm from "../components/warehouses/WarehouseForm";

function Warehouses() {
  const [warehouses, setWarehouses] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [showForm, setShowForm] = useState(false);
  const [editingWarehouse, setEditingWarehouse] = useState(null);
  const [successMessage, setSuccessMessage] = useState("");

  useEffect(() => {
    loadWarehouses();
  }, []);

  const loadWarehouses = async () => {
    try {
      setLoading(true);
      setError(null);
      const response = await warehouseApi.getAll();
      setWarehouses(response.data);
    } catch (err) {
      setError("Failed to load warehouses");
      console.error("Error loading warehouses:", err);
    } finally {
      setLoading(false);
    }
  };

  const handleCreate = () => {
    setEditingWarehouse(null);
    setShowForm(true);
    setSuccessMessage("");
  };

  const handleEdit = (warehouse) => {
    setEditingWarehouse(warehouse);
    setShowForm(true);
    setSuccessMessage("");
  };

  const handleSubmit = async (formData) => {
    try {
      if (editingWarehouse) {
        // Update existing warehouse
        await warehouseApi.update(editingWarehouse.id, formData);
        setSuccessMessage("Warehouse updated successfully!");
      } else {
        // Create new warehouse
        await warehouseApi.create(formData);
        setSuccessMessage("Warehouse created successfully!");
      }

      setShowForm(false);
      setEditingWarehouse(null);
      loadWarehouses();

      // Clear success message after 3 seconds
      setTimeout(() => setSuccessMessage(""), 3000);
    } catch (err) {
      setError(
        "Failed to save warehouse: " + (err.response?.data || err.message)
      );
      console.error("Error saving warehouse:", err);
    }
  };

  const handleDelete = async (warehouse) => {
    if (!window.confirm(`Are you sure you want to delete "${warehouse.name}"?`))
      return;

    try {
      await warehouseApi.delete(warehouse.id);
      setSuccessMessage("Warehouse deleted successfully!");
      loadWarehouses();

      setTimeout(() => setSuccessMessage(""), 3000);
    } catch (err) {
      setError(
        "Failed to delete warehouse: " + (err.response?.data || err.message)
      );
      console.error("Error deleting warehouse:", err);
    }
  };

  const handleCancel = () => {
    setShowForm(false);
    setEditingWarehouse(null);
  };

  return (
    <div>
      <div className="page-header">
        <h2>Warehouse Management</h2>
        {!showForm && (
          <button className="btn btn-primary" onClick={handleCreate}>
            + Create Warehouse
          </button>
        )}
      </div>

      {successMessage && (
        <div className="success-message">{successMessage}</div>
      )}

      {error && <div className="error-message">{error}</div>}

      {showForm && (
        <WarehouseForm
          key={editingWarehouse?.id || "new"}
          warehouse={editingWarehouse}
          onSubmit={handleSubmit}
          onCancel={handleCancel}
        />
      )}

      {loading ? (
        <p className="loading">Loading warehouses...</p>
      ) : (
        <WarehouseList
          warehouses={warehouses}
          onEdit={handleEdit}
          onDelete={handleDelete}
        />
      )}
    </div>
  );
}

export default Warehouses;
