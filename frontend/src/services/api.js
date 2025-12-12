import axios from "axios";

// server address
const API_BASE_URL = "http://localhost:8080/api";
// Create axios instance with default config
const apiClient = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    "Content-Type": "application/json",
  },
});

export const warehouseApi = {
  getAll: () => apiClient.get("/warehouses"),
  getById: (id) => apiClient.get(`/warehouses/${id}`),
  create: (warehouse) => apiClient.post("/warehouses", warehouse),
  update: (id, warehouse) => apiClient.put(`/warehouses/${id}`, warehouse),
  delete: (id) => apiClient.delete(`/warehouses/${id}`),
};

export const sectionApi = {
  getAll: () => apiClient.get("/sections"),
  getByWarehouse: (warehouseId) => apiClient.get(`/sections/${warehouseId}`),
  getByWarehouseWithUsage: (warehouseId) =>
    apiClient.get(`/sections/${warehouseId}/with-usage`),
  getById: (warehouseId, sectionNumber) =>
    apiClient.get(`/sections/${warehouseId}/${sectionNumber}`),
  create: (section) => apiClient.post("/sections", section),
  update: (warehouseId, sectionNumber, section) =>
    apiClient.put(`/sections/${warehouseId}/${sectionNumber}`, section),
  delete: (warehouseId, sectionNumber) =>
    apiClient.delete(`/sections/${warehouseId}/${sectionNumber}`),
};

export const itemApi = {
  getAll: () => apiClient.get("/items"),
  getBySku: (sku) => apiClient.get(`/items/${sku}`),
  create: (item) => apiClient.post("/items", item),
  update: (sku, item) => apiClient.put(`/items/${sku}`, item),
  delete: (sku) => apiClient.delete(`/items/${sku}`),
};

export const inventoryApi = {
  // Send post request to backend
  create: (inventory) => apiClient.post("/inventory", inventory),
  // Other functions ...
  getAll: () => apiClient.get("/inventory"),
  getByItem: (itemSku) => apiClient.get(`/inventory/item/${itemSku}`),
  getByWarehouse: (warehouseId) =>
    apiClient.get(`/inventory/warehouse/${warehouseId}`),
  getBySection: (warehouseId, sectionNumber) =>
    apiClient.get(`/inventory/${warehouseId}/${sectionNumber}`),
  getById: (itemSku, warehouseId, sectionNumber) =>
    apiClient.get(`/inventory/${itemSku}/${warehouseId}/${sectionNumber}`),
  update: (itemSku, warehouseId, sectionNumber, inventory) =>
    apiClient.put(
      `/inventory/${itemSku}/${warehouseId}/${sectionNumber}`,
      inventory
    ),
  delete: (itemSku, warehouseId, sectionNumber) =>
    apiClient.delete(`/inventory/${itemSku}/${warehouseId}/${sectionNumber}`),
};
