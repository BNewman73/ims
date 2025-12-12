package com.skillstorm.ims.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.skillstorm.ims.entity.Inventory;
import com.skillstorm.ims.entity.InventoryPK;
import com.skillstorm.ims.entity.Item;
import com.skillstorm.ims.exception.DuplicateResourceException;
import com.skillstorm.ims.exception.InsufficientCapacityException;
import com.skillstorm.ims.exception.ResourceNotFoundException;
import com.skillstorm.ims.repository.InventoryRepository;

@Service
public class InventoryService {
  private InventoryRepository ir;
  private CapacityService cs;
  private ItemService is;

  public InventoryService(InventoryRepository ir, CapacityService cs, ItemService is) {
    this.ir = ir;
    this.cs = cs;
    this.is = is;
  }

  public List<Inventory> findAll() {
    return ir.findAll();
  }

  public List<Inventory> findByItemSku(String sku) {
    return ir.findByItemSku(sku);
  }

  public List<Inventory> findByWarehouseId(Integer id) {
    return ir.findByWarehouseId(id);
  }

  public List<Inventory> findBySectionPK(Integer warehouseId, Integer sectionNumber) {
    return ir.findByWarehouseIdAndSectionNumber(warehouseId, sectionNumber);
  }

  public Inventory findByPK(InventoryPK inventoryPK) {
    Optional<Inventory> inventory = ir.findById(inventoryPK);
    if (!inventory.isPresent())
      throw new ResourceNotFoundException("Inventory", inventoryPK.toString());
    return inventory.get();
  }

  public Inventory create(Inventory i) {
    String sku = i.getItemSku();
    Integer warehouseId = i.getWarehouseId();
    Integer sectionNumber = i.getSectionNumber();
    // ensure unique instance
    throwIfPresent(new InventoryPK(sku, warehouseId, sectionNumber));
    // ensure sufficient capacity in section to add inventory instance
    validateCapacity(warehouseId, sectionNumber, sku, i.getQuantity());
    // call inventory repository
    return ir.save(i);
  }

  public Inventory update(Inventory i) {
    String sku = i.getItemSku();
    Integer warehouseId = i.getWarehouseId();
    Integer sectionNumber = i.getSectionNumber();
    Inventory current = findByPK(new InventoryPK(sku, warehouseId, sectionNumber));
    int quantityDifference = i.getQuantity() - current.getQuantity();
    if (quantityDifference > 0) {
      validateCapacity(warehouseId, sectionNumber, sku, quantityDifference);
    }

    return ir.save(i);
  }

  public void delete(String itemSku, Integer warehouseId, Integer sectionNumber) {
    InventoryPK pk = new InventoryPK(itemSku, warehouseId, sectionNumber);
    ir.deleteById(pk);
  }

  public void throwIfAbsent(InventoryPK inventoryPK) {
    if (!ir.findById(inventoryPK).isPresent())
      throw new ResourceNotFoundException("Inventory", inventoryPK.toString());
  }

  // throws custom DuplicateResourceException for custom GlobalExceptionHandler
  public void throwIfPresent(InventoryPK inventoryPK) {
    if (ir.findById(inventoryPK).isPresent())
      throw new DuplicateResourceException("Inventory", inventoryPK.toString());
  }

  private void validateCapacity(Integer warehouseId, Integer sectionNumber,
      String itemSku, Integer quantity) {
    if (!cs.hasCapacity(itemSku, warehouseId, sectionNumber, quantity)) {
      // Get details for error message
      Item item = is.findBySku(itemSku);
      int volumeNeeded = item.getVolume() * quantity;
      int currentUsage = cs.calculateCurrentUsage(warehouseId, sectionNumber);
      int remainingCapacity = cs.calculateRemainingCapacity(warehouseId,
          sectionNumber);
      int sectionCapacity = currentUsage + remainingCapacity;

      throw new InsufficientCapacityException(
          String.format("Cannot add %d units of %s: would exceed section capacity by %d units",
              quantity, itemSku, volumeNeeded - remainingCapacity),
          sectionCapacity,
          currentUsage,
          volumeNeeded);
    }
  }

}
