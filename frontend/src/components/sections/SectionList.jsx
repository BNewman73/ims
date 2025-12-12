function SectionList({ sections, onEdit, onDelete, onViewInventory }) {
  if (sections.length === 0) {
    return (
      <p className="no-data">No sections found. Create one to get started!</p>
    );
  }

  return (
    <div className="list">
      {sections.map((section) => {
        const usedCapacity = section.currentUsage || 0;
        const totalCapacity = section.capacity;
        const percentUsed =
          totalCapacity > 0
            ? Math.round((usedCapacity / totalCapacity) * 100)
            : 0;

        return (
          <div
            key={`${section.warehouseId}-${section.sectionNumber}`}
            className="list-card"
          >
            <div className="list-info">
              <h3>Section {section.sectionNumber}</h3>
              <p className="list-info">
                Capacity: {usedCapacity} / {totalCapacity} (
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
            <div className="list-actions">
              <button
                className="btn btn-primary"
                onClick={() => onViewInventory(section)}
              >
                View Inventory
              </button>
              <button
                className="btn btn-secondary"
                onClick={() => onEdit(section)}
              >
                Edit
              </button>
              <button
                className="btn btn-danger"
                onClick={() => onDelete(section)}
              >
                Delete
              </button>
            </div>
          </div>
        );
      })}
    </div>
  );
}

export default SectionList;
