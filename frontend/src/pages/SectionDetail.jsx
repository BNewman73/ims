import { useState, useEffect } from "react";
import { useParams, useNavigate } from "react-router-dom";
import {
  warehouseApi,
  sectionApi,
  inventoryApi,
  itemApi,
} from "../services/api";
import InventoryList from "../components/inventory/InventoryList";
import InventoryForm from "../components/inventory/InventoryForm";

function SectionDetail() {
  const { warehouseId, sectionNumber } = useParams();
  const navigate = useNavigate();

  const [warehouse, setWarehouse] = useState(null);
  const [section, setSection] = useState(null);
  const [inventory, setInventory] = useState([]);
  const [items, setItems] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [showForm, setShowForm] = useState(false);
  const [editingInventory, setEditingInventory] = useState(null);
  const [successMessage, setSuccessMessage] = useState("");

  useEffect(() => {
    loadSectionAndInventory();
  }, [warehouseId, sectionNumber]);

  const loadSectionAndInventory = async () => {
    try {
      setLoading(true);
      setError(null);

      const [warehouseRes, sectionRes, inventoryRes, itemsRes] =
        await Promise.all([
          warehouseApi.getById(warehouseId),
          sectionApi.getById(warehouseId, sectionNumber),
          inventoryApi.getBySection(warehouseId, sectionNumber),
          itemApi.getAll(),
        ]);

      setWarehouse(warehouseRes.data);
      setSection(sectionRes.data);
      setInventory(inventoryRes.data);
      setItems(itemsRes.data);
    } catch (err) {
      setError("Failed to load section details");
      console.error("Error loading section details:", err);
    } finally {
      setLoading(false);
    }
  };

  // "+ Add Inventory" button handler
  const handleCreate = () => {
    // React state variables
    setEditingInventory(null); // creating new inventory instance, not editing existing one
    setShowForm(true); // display inventory instance form
    setSuccessMessage(""); // clear previous message
    // triggers re-render
  };

  const handleEdit = (inv) => {
    setEditingInventory(inv);
    setShowForm(true);
    setSuccessMessage("");
  };

  const handleSubmit = async (formData) => {
    try {
      // else path taken (creating new instance)
      if (editingInventory) {
        // Update existing inventory
        await inventoryApi.update(
          formData.itemSku,
          formData.warehouseId,
          formData.sectionNumber,
          formData
        );
        setSuccessMessage("Inventory updated successfully!");
      } else {
        // Create new inventory
        await inventoryApi.create(formData);
        setSuccessMessage("Inventory added successfully!");
      }
      // reset some states
      setShowForm(false);
      setEditingInventory(null);
      // refresh inventory displayed to include new instance
      loadSectionAndInventory();
      setTimeout(() => setSuccessMessage(""), 3000);
    } catch (err) {
      const errorMessage =
        err.response?.data?.message || err.response?.data || err.message;
      setError("Failed to save inventory: " + errorMessage);
      console.error("Error saving inventory:", err);
    }
  };

  const handleDelete = async (inv) => {
    if (
      !window.confirm(
        `Are you sure you want to remove ${inv.itemSku} from this section?`
      )
    ) {
      return;
    }

    try {
      await inventoryApi.delete(
        inv.itemSku,
        inv.warehouseId,
        inv.sectionNumber
      );
      setSuccessMessage("Inventory removed successfully!");
      loadSectionAndInventory();

      setTimeout(() => setSuccessMessage(""), 3000);
    } catch (err) {
      setError(
        "Failed to delete inventory: " + (err.response?.data || err.message)
      );
      console.error("Error deleting inventory:", err);
    }
  };

  const handleCancel = () => {
    setShowForm(false);
    setEditingInventory(null);
    setError(null);
  };

  if (loading) {
    return <p className="loading">Loading section details...</p>;
  }

  if (!section || !warehouse) {
    return <p className="error-message">Section not found</p>;
  }

  const calculateCapacityUsage = () => {
    let totalUsed = 0;
    inventory.forEach((inv) => {
      const item = items.find((i) => i.sku === inv.itemSku);
      if (item) {
        totalUsed += item.volume * inv.quantity;
      }
    });
    return totalUsed;
  };

  const currentUsage = calculateCapacityUsage();
  const percentUsed =
    section.capacity > 0
      ? Math.round((currentUsage / section.capacity) * 100)
      : 0;

  return (
    <div className="">
      <button
        className="btn-back"
        onClick={() => navigate(`/warehouses/${warehouseId}`)}
      >
        ← Back to {warehouse.name}
      </button>

      <div className="page-header">
        <div>
          <h2>
            {warehouse.name} - Section {section.sectionNumber}
          </h2>
          <p className="">{warehouse.location}</p>
          <p className="">
            Capacity: {currentUsage} / {section.capacity} (
            <span
              style={
                percentUsed > 90
                  ? { color: "#721c24" }
                  : percentUsed > 80
                  ? { color: "#ffbb00" }
                  : { color: "#155724" }
              }
            >
              {percentUsed}%
            </span>
            )
          </p>
        </div>
        {!showForm && (
          <button className="btn btn-primary" onClick={handleCreate}>
            + Add Inventory
          </button>
        )}
      </div>

      {successMessage && (
        <div className="success-message">{successMessage}</div>
      )}

      {error && <div className="error-message">{error}</div>}

      {/**
       * form now showing on this render
       * pass relevant variables and functions (event handlers) as props to form component
       * */}
      {showForm && (
        <InventoryForm
          key={editingInventory?.itemSku || "new"} // new
          inventory={editingInventory} // null
          warehouseId={parseInt(warehouseId)}
          sectionNumber={parseInt(sectionNumber)}
          onSubmit={handleSubmit}
          onCancel={handleCancel}
        />
      )}

      <div className="details">
        <h3>Inventory</h3>
        <InventoryList
          inventory={inventory}
          items={items}
          onEdit={handleEdit}
          onDelete={handleDelete}
        />
      </div>
    </div>
  );
}

export default SectionDetail;
