function ItemList({ items, onEdit, onDelete }) {
  if (items.length === 0) {
    return (
      <p className="no-data">No items found. Create one to get started!</p>
    );
  }

  return (
    <div className="list">
      {items.map((item) => (
        <div key={item.sku} className="list-card">
          <div className="list-info">
            <h3>{item.name}</h3>
            <p className="list-text bold">SKU: {item.sku}</p>
            <p className="list-text italic">
              {item.description || "No description"}
            </p>
            <p className="list-text">Volume: {item.volume}</p>
          </div>
          <div className="list-actions">
            <button className="btn btn-secondary" onClick={() => onEdit(item)}>
              Edit
            </button>
            <button className="btn btn-danger" onClick={() => onDelete(item)}>
              Delete
            </button>
          </div>
        </div>
      ))}
    </div>
  );
}

export default ItemList;
