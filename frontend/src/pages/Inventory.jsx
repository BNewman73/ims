import { useState, useEffect } from "react";
import { inventoryApi, warehouseApi, itemApi } from "../services/api";
import "./Inventory.css";

function Inventory() {
  const [inventory, setInventory] = useState([]);
  const [warehouses, setWarehouses] = useState([]);
  const [items, setItems] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  // Filter states
  const [searchSku, setSearchSku] = useState("");
  const [searchWarehouse, setSearchWarehouse] = useState("");

  useEffect(() => {
    loadInventoryData();
  }, []);

  const loadInventoryData = async () => {
    try {
      setLoading(true);
      setError(null);

      const [inventoryRes, warehousesRes, itemsRes] = await Promise.all([
        inventoryApi.getAll(),
        warehouseApi.getAll(),
        itemApi.getAll(),
      ]);

      setInventory(inventoryRes.data);
      setWarehouses(warehousesRes.data);
      setItems(itemsRes.data);
    } catch (err) {
      setError("Failed to load inventory data");
      console.error("Error loading inventory:", err);
    } finally {
      setLoading(false);
    }
  };

  // Get warehouse name by ID
  const getWarehouseName = (warehouseId) => {
    const warehouse = warehouses.find((w) => w.id === warehouseId);
    return warehouse ? warehouse.name : `Warehouse ${warehouseId}`;
  };

  // Get item details by SKU
  const getItemDetails = (sku) => {
    const item = items.find((i) => i.sku === sku);
    return item || { name: "Unknown Item", volume: 0 };
  };

  // Filter inventory based on search criteria
  const getFilteredInventory = () => {
    return inventory.filter((inv) => {
      const matchesSku =
        searchSku === "" ||
        inv.itemSku.toLowerCase().includes(searchSku.toLowerCase());

      const warehouseName = getWarehouseName(inv.warehouseId);
      const matchesWarehouse =
        searchWarehouse === "" ||
        warehouseName.toLowerCase().includes(searchWarehouse.toLowerCase()) ||
        inv.warehouseId.toString().includes(searchWarehouse);

      return matchesSku && matchesWarehouse;
    });
  };

  const filteredInventory = getFilteredInventory();

  if (loading) {
    return <p className="loading">Loading inventory...</p>;
  }

  return (
    <div className="inventory-page">
      <div className="page-header">
        <h2>Inventory Overview</h2>
      </div>

      {error && <div className="error-message">{error}</div>}

      {/* Search/Filter Section */}
      <div className="filter-container">
        <div className="filter-group">
          <label htmlFor="searchSku">Filter by Item SKU:</label>
          <input
            type="text"
            id="searchSku"
            placeholder="Enter SKU to filter..."
            value={searchSku}
            onChange={(e) => setSearchSku(e.target.value)}
          />
        </div>

        <div className="filter-group">
          <label htmlFor="searchWarehouse">Filter by Warehouse:</label>
          <input
            type="text"
            id="searchWarehouse"
            placeholder="Enter warehouse name or ID..."
            value={searchWarehouse}
            onChange={(e) => setSearchWarehouse(e.target.value)}
          />
        </div>

        {(searchSku || searchWarehouse) && (
          <button
            className="btn btn-secondary clear-filters"
            onClick={() => {
              setSearchSku("");
              setSearchWarehouse("");
            }}
          >
            Clear Filters
          </button>
        )}
      </div>

      {/* Results Summary */}
      <div className="results-summary">
        Showing {filteredInventory.length} of {inventory.length} inventory
        records
      </div>

      {/* Inventory List */}
      {filteredInventory.length === 0 ? (
        <p className="no-data">
          {inventory.length === 0
            ? "No inventory records found."
            : "No inventory matches your filters."}
        </p>
      ) : (
        <div className="inventory-list">
          {filteredInventory.map((inv) => {
            const item = getItemDetails(inv.itemSku);
            const warehouseName = getWarehouseName(inv.warehouseId);
            const totalVolume = item.volume * inv.quantity;

            return (
              <div
                key={`${inv.itemSku}-${inv.warehouseId}-${inv.sectionNumber}`}
                className="inventory-card"
              >
                <div className="inventory-main-info">
                  <h3>{item.name}</h3>
                  <p className="item-sku">SKU: {inv.itemSku}</p>
                </div>

                <div className="inventory-details">
                  <div className="detail-row">
                    <span className="detail-label">Warehouse:</span>
                    <span className="detail-value">{warehouseName}</span>
                  </div>
                  <div className="detail-row">
                    <span className="detail-label">Section:</span>
                    <span className="detail-value">{inv.sectionNumber}</span>
                  </div>
                  <div className="detail-row">
                    <span className="detail-label">Quantity:</span>
                    <span className="detail-value">{inv.quantity}</span>
                  </div>
                  <div className="detail-row">
                    <span className="detail-label">Volume per unit:</span>
                    <span className="detail-value">{item.volume}</span>
                  </div>
                  <div className="detail-row">
                    <span className="detail-label">Total volume:</span>
                    <span className="detail-value total-volume">
                      {totalVolume}
                    </span>
                  </div>
                </div>
              </div>
            );
          })}
        </div>
      )}
    </div>
  );
}

export default Inventory;
