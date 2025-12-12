import { useState } from "react";

function SectionForm({ section, warehouseId, onSubmit, onCancel }) {
  const [formData, setFormData] = useState({
    warehouseId: warehouseId,
    sectionNumber: section?.sectionNumber || "",
    capacity: section?.capacity || "",
  });

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = (e) => {
    e.preventDefault();

    const data = {
      warehouseId: parseInt(formData.warehouseId),
      sectionNumber: parseInt(formData.sectionNumber),
      capacity: parseInt(formData.capacity),
    };

    onSubmit(data);
  };

  return (
    <div className="form-container">
      <h3>{section ? "Edit Section" : "Create New Section"}</h3>
      <form onSubmit={handleSubmit}>
        <div className="form-group">
          <label htmlFor="sectionNumber">Section Number *</label>
          <input
            type="number"
            id="sectionNumber"
            name="sectionNumber"
            value={formData.sectionNumber}
            onChange={handleChange}
            required
            min="1"
            placeholder="Enter section number"
            disabled={section !== null}
          />
          {section && (
            <small className="form-hint">
              Section number cannot be changed
            </small>
          )}
        </div>

        <div className="form-group">
          <label htmlFor="capacity">Capacity *</label>
          <input
            type="number"
            id="capacity"
            name="capacity"
            value={formData.capacity}
            onChange={handleChange}
            required
            min="1"
            placeholder="Enter capacity"
          />
        </div>

        <div className="form-actions">
          <button type="submit" className="btn btn-primary">
            {section ? "Update" : "Create"}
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

export default SectionForm;
