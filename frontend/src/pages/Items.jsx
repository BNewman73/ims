import { useState, useEffect } from "react";
import { itemApi } from "../services/api";
import ItemList from "../components/items/ItemList";
import ItemForm from "../components/items/ItemForm";

function Items() {
  const [items, setItems] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [showForm, setShowForm] = useState(false);
  const [editingItem, setEditingItem] = useState(null);
  const [successMessage, setSuccessMessage] = useState("");

  useEffect(() => {
    loadItems();
  }, []);

  const loadItems = async () => {
    try {
      setLoading(true);
      setError(null);
      const response = await itemApi.getAll();
      setItems(response.data);
    } catch (err) {
      setError("Failed to load items");
      console.error("Error loading items:", err);
    } finally {
      setLoading(false);
    }
  };

  const handleCreate = () => {
    setEditingItem(null);
    setShowForm(true);
    setSuccessMessage("");
  };

  const handleEdit = (item) => {
    setEditingItem(item);
    setShowForm(true);
    setSuccessMessage("");
  };

  const handleSubmit = async (formData) => {
    try {
      if (editingItem) {
        // Update existing item
        await itemApi.update(editingItem.sku, formData);
        setSuccessMessage("Item updated successfully!");
      } else {
        // Create new item
        await itemApi.create(formData);
        setSuccessMessage("Item created successfully!");
      }

      setShowForm(false);
      setEditingItem(null);
      loadItems();

      setTimeout(() => setSuccessMessage(""), 3000);
    } catch (err) {
      const errorMessage =
        err.response?.data?.message || err.response?.data || err.message;
      setError("Failed to save item: " + errorMessage);
      console.error("Error saving item:", err);
    }
  };

  const handleDelete = async (item) => {
    if (!window.confirm(`Are you sure you want to delete "${item.name}"?`)) {
      return;
    }

    try {
      await itemApi.delete(item.sku);
      setSuccessMessage("Item deleted successfully!");
      loadItems();

      setTimeout(() => setSuccessMessage(""), 3000);
    } catch (err) {
      const errorMessage =
        err.response?.data?.message || err.response?.data || err.message;
      setError("Failed to delete item: " + errorMessage);
      console.error("Error deleting item:", err);
    }
  };

  const handleCancel = () => {
    setShowForm(false);
    setEditingItem(null);
  };

  return (
    <div className="items-page">
      <div className="page-header">
        <h2>Item Catalog</h2>
        {!showForm && (
          <button className="btn btn-primary" onClick={handleCreate}>
            + Create Item
          </button>
        )}
      </div>

      {successMessage && (
        <div className="success-message">{successMessage}</div>
      )}

      {error && <div className="error-message">{error}</div>}

      {showForm && (
        <ItemForm
          key={editingItem?.sku || "new"}
          item={editingItem}
          onSubmit={handleSubmit}
          onCancel={handleCancel}
        />
      )}

      {loading ? (
        <p className="loading">Loading items...</p>
      ) : (
        <ItemList items={items} onEdit={handleEdit} onDelete={handleDelete} />
      )}
    </div>
  );
}

export default Items;
