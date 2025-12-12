function InventoryList({ inventory, items, onEdit, onDelete }) {
  if (inventory.length === 0) {
    return (
      <p className="no-data">
        No inventory in this section. Add items to get started!
      </p>
    );
  }

  return (
    <div className="list">
      {inventory.map((inv) => {
        // Find the item details
        const item = items.find((i) => i.sku === inv.itemSku);
        const itemName = item ? item.name : "Unknown Item";
        const itemVolume = item ? item.volume : 0;
        const totalVolume = itemVolume * inv.quantity;

        return (
          <div key={inv.itemSku} className="list-card">
            <div className="list-info">
              <h3>{itemName}</h3>
              <p className="list-text">SKU: {inv.itemSku}</p>
              <p className="list-text">
                Quantity: {inv.quantity} | Volume per unit: {itemVolume} | Total
                volume: {totalVolume}
              </p>
            </div>
            <div className="list-actions">
              <button className="btn btn-secondary" onClick={() => onEdit(inv)}>
                Update Qty
              </button>
              <button className="btn btn-danger" onClick={() => onDelete(inv)}>
                Remove
              </button>
            </div>
          </div>
        );
      })}
    </div>
  );
}

export default InventoryList;
