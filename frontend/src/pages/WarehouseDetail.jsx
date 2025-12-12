import { useState, useEffect } from "react";
import { useParams, useNavigate } from "react-router-dom";
import { warehouseApi, sectionApi } from "../services/api";
import SectionList from "../components/sections/SectionList";
import SectionForm from "../components/sections/SectionForm";

function WarehouseDetail() {
  const { id } = useParams();
  const navigate = useNavigate();

  const [warehouse, setWarehouse] = useState(null);
  const [sections, setSections] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [showForm, setShowForm] = useState(false);
  const [editingSection, setEditingSection] = useState(null);
  const [successMessage, setSuccessMessage] = useState("");

  useEffect(() => {
    loadWarehouseAndSections();
  }, [id]);

  const loadWarehouseAndSections = async () => {
    try {
      setLoading(true);
      setError(null);

      // Use new endpoint that includes capacity calculations
      const [warehouseRes, sectionsRes] = await Promise.all([
        warehouseApi.getById(id),
        sectionApi.getByWarehouseWithUsage(id),
      ]);

      setWarehouse(warehouseRes.data);
      setSections(sectionsRes.data);
    } catch (err) {
      setError("Failed to load warehouse details");
      console.error("Error loading warehouse details:", err);
    } finally {
      setLoading(false);
    }
  };

  const calculateWarehouseUsage = () => {
    let totalCapacity = 0;
    let totalUsed = 0;

    sections.forEach((section) => {
      totalCapacity += section.capacity;
      totalUsed += section.currentUsage;
    });

    return { totalCapacity, totalUsed };
  };

  const handleCreate = () => {
    setEditingSection(null);
    setShowForm(true);
    setSuccessMessage("");
  };

  const handleEdit = (section) => {
    setEditingSection(section);
    setShowForm(true);
    setSuccessMessage("");
  };

  const handleSubmit = async (formData) => {
    try {
      if (editingSection) {
        await sectionApi.update(
          formData.warehouseId,
          formData.sectionNumber,
          formData
        );
        setSuccessMessage("Section updated successfully!");
      } else {
        await sectionApi.create(formData);
        setSuccessMessage("Section created successfully!");
      }

      setShowForm(false);
      setEditingSection(null);
      loadWarehouseAndSections();

      setTimeout(() => setSuccessMessage(""), 3000);
    } catch (err) {
      setError(
        "Failed to save section: " + (err.response?.data || err.message)
      );
      console.error("Error saving section:", err);
    }
  };

  const handleDelete = async (section) => {
    if (
      !window.confirm(
        `Are you sure you want to delete Section ${section.sectionNumber}?`
      )
    ) {
      return;
    }

    try {
      await sectionApi.delete(section.warehouseId, section.sectionNumber);
      setSuccessMessage("Section deleted successfully!");
      loadWarehouseAndSections();

      setTimeout(() => setSuccessMessage(""), 3000);
    } catch (err) {
      setError(
        "Failed to delete section: " + (err.response?.data || err.message)
      );
      console.error("Error deleting section:", err);
    }
  };

  const handleViewInventory = (section) => {
    navigate(
      `/warehouses/${section.warehouseId}/sections/${section.sectionNumber}`
    );
  };

  const handleCancel = () => {
    setShowForm(false);
    setEditingSection(null);
  };

  if (loading) {
    return <p className="loading">Loading warehouse details...</p>;
  }

  if (!warehouse) {
    return <p className="error-message">Warehouse not found</p>;
  }

  const { totalCapacity, totalUsed } = calculateWarehouseUsage();
  const warehousePercentUsed =
    totalCapacity > 0 ? Math.round((totalUsed / totalCapacity) * 100) : 0;

  return (
    <div>
      <button className="btn-back" onClick={() => navigate("/warehouses")}>
        ← Back to Warehouses
      </button>

      <div className="page-header">
        <div>
          <h2>{warehouse.name}</h2>
          <p className="">{warehouse.location}</p>
          {sections.length > 0 && (
            <p className="">
              Total Capacity: {totalUsed} / {totalCapacity} (
              <span
                style={
                  warehousePercentUsed > 90
                    ? { color: "#721c24" }
                    : warehousePercentUsed > 80
                    ? { color: "#ffbb00" }
                    : { color: "#155724" }
                }
              >
                {warehousePercentUsed}%
              </span>
              )
            </p>
          )}
        </div>
        {!showForm && (
          <button className="btn btn-primary" onClick={handleCreate}>
            + Add Section
          </button>
        )}
      </div>

      {successMessage && (
        <div className="success-message">{successMessage}</div>
      )}

      {error && <div className="error-message">{error}</div>}

      {showForm && (
        <SectionForm
          key={editingSection?.sectionNumber || "new"}
          section={editingSection}
          warehouseId={parseInt(id)}
          onSubmit={handleSubmit}
          onCancel={handleCancel}
        />
      )}

      <div className="details">
        <h3>Sections</h3>
        <SectionList
          sections={sections}
          warehouseId={parseInt(id)}
          onEdit={handleEdit}
          onDelete={handleDelete}
          onViewInventory={handleViewInventory}
        />
      </div>
    </div>
  );
}

export default WarehouseDetail;
