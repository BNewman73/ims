import { useState } from "react";

function WarehouseForm({ warehouse, onSubmit, onCancel }) {
  const [formData, setFormData] = useState({
    name: warehouse?.name || "",
    location: warehouse?.location || "",
  });

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    onSubmit(formData);
  };

  return (
    <div className="form-container">
      <h3>{warehouse ? "Edit Warehouse" : "Create New Warehouse"}</h3>
      <form onSubmit={handleSubmit}>
        <div className="form-group">
          <label htmlFor="name">Warehouse Name *</label>
          <input
            type="text"
            id="name"
            name="name"
            value={formData.name}
            onChange={handleChange}
            required
            placeholder="Enter warehouse name"
          />
        </div>

        <div className="form-group">
          <label htmlFor="location">Location *</label>
          <input
            type="text"
            id="location"
            name="location"
            value={formData.location}
            onChange={handleChange}
            required
            placeholder="Enter warehouse location"
          />
        </div>

        <div className="form-actions">
          <button type="submit" className="btn btn-primary">
            {warehouse ? "Update" : "Create"}
          </button>
          <button
            type="button"
            className="btn btn-secondary"
            onClick={onCancel}
          >
            Cancel
          </button>
        </div>
      </form>
    </div>
  );
}

export default WarehouseForm;
