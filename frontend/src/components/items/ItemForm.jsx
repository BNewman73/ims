import { useState } from "react";

function ItemForm({ item, onSubmit, onCancel }) {
  const [formData, setFormData] = useState({
    sku: item?.sku || "",
    name: item?.name || "",
    description: item?.description || "",
    volume: item?.volume || "",
  });

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = (e) => {
    e.preventDefault();

    // Convert volume to number
    const data = {
      sku: formData.sku.trim(),
      name: formData.name.trim(),
      description: formData.description.trim(),
      volume: parseInt(formData.volume),
    };

    onSubmit(data);
  };

  return (
    <div className="form-container">
      <h3>{item ? "Edit Item" : "Create New Item"}</h3>
      <form onSubmit={handleSubmit}>
        <div className="form-group">
          <label htmlFor="sku">SKU *</label>
          <input
            type="text"
            id="sku"
            name="sku"
            value={formData.sku}
            onChange={handleChange}
            required
            placeholder="Enter item SKU"
            disabled={item !== null}
          />
          {item && <small className="form-hint">SKU cannot be changed</small>}
        </div>

        <div className="form-group">
          <label htmlFor="name">Name *</label>
          <input
            type="text"
            id="name"
            name="name"
            value={formData.name}
            onChange={handleChange}
            required
            placeholder="Enter item name"
          />
        </div>

        <div className="form-group">
          <label htmlFor="description">Description</label>
          <textarea
            id="description"
            name="description"
            value={formData.description}
            onChange={handleChange}
            placeholder="Enter item description (optional)"
            rows="3"
          />
        </div>

        <div className="form-group">
          <label htmlFor="volume">Volume *</label>
          <input
            type="number"
            id="volume"
            name="volume"
            value={formData.volume}
            onChange={handleChange}
            required
            min="1"
            placeholder="Enter volume per unit"
          />
        </div>

        <div className="form-actions">
          <button type="submit" className="btn btn-primary">
            {item ? "Update" : "Create"}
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

export default ItemForm;
