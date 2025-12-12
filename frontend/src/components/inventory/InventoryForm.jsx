import { useState } from "react";

function InventoryForm({
  inventory,
  warehouseId,
  sectionNumber,
  onSubmit,
  onCancel,
}) {
  // formData will be sent as requestBody
  const [formData, setFormData] = useState({
    itemSku: inventory?.itemSku || "", // input field
    warehouseId: warehouseId,
    sectionNumber: sectionNumber,
    quantity: inventory?.quantity || "", // input field
  });

  // React controlled form
  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    // sanitize data
    const data = {
      itemSku: formData.itemSku.trim(),
      warehouseId: parseInt(formData.warehouseId),
      sectionNumber: parseInt(formData.sectionNumber),
      quantity: parseInt(formData.quantity),
    };
    // call parent handler
    onSubmit(data);
  };

  return (
    <div className="form-container">
      <h3>{inventory ? "Update Inventory Quantity" : "Add Inventory"}</h3>
      <form onSubmit={handleSubmit}>
        <div className="form-group">
          <label htmlFor="itemSku">Item SKU *</label>
          <input
            type="text"
            id="itemSku"
            name="itemSku"
            value={formData.itemSku}
            onChange={handleChange}
            required
            placeholder="Enter item SKU"
            disabled={inventory !== null}
          />
          {inventory && (
            <small className="form-hint">Item SKU cannot be changed</small>
          )}
        </div>

        <div className="form-group">
          <label htmlFor="quantity">Quantity *</label>
          <input
            type="number"
            id="quantity"
            name="quantity"
            value={formData.quantity}
            onChange={handleChange}
            required
            min="1"
            placeholder="Enter quantity"
          />
        </div>

        <div className="form-actions">
          <button type="submit" className="btn btn-primary">
            {inventory ? "Update" : "Add"}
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

export default InventoryForm;
