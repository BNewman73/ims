package com.skillstorm.ims.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.skillstorm.ims.entity.Inventory;
import com.skillstorm.ims.entity.Item;
import com.skillstorm.ims.entity.Section;
import com.skillstorm.ims.entity.SectionPK;
import com.skillstorm.ims.exception.ResourceNotFoundException;
import com.skillstorm.ims.repository.InventoryRepository;
import com.skillstorm.ims.repository.ItemRepository;
import com.skillstorm.ims.repository.SectionRepository;

@Service
public class CapacityService {
  private InventoryRepository inventoryRepo;
  private ItemRepository itemRepo;
  private SectionRepository sectionRepo;

  public CapacityService(InventoryRepository inventoryRepo, ItemRepository itemRepo, SectionRepository sectionRepo) {
    this.inventoryRepo = inventoryRepo;
    this.itemRepo = itemRepo;
    this.sectionRepo = sectionRepo;
  }

  /*
   * volume currently used in a section
   * volume = SUM(item.volume * item.quantity) for all items in section
   */
  public int calculateCurrentUsage(Integer warehouseId, Integer sectionNumber) {
    List<Inventory> inventories = inventoryRepo.findByWarehouseIdAndSectionNumber(warehouseId, sectionNumber);
    int volume = 0;
    for (Inventory inventory : inventories) {
      Optional<Item> item = itemRepo.findById(inventory.getItemSku());
      if (item.isPresent()) {
        volume += inventory.getQuantity() * item.get().getVolume();
      } else {
        throw new ResourceNotFoundException("Item", inventory.getItemSku());
      }
    }
    return volume;
  }

  /*
   * calculate remaining capacity (volume) in a section
   */
  public int calculateRemainingCapacity(Integer warehouseId, Integer sectionNumber) {
    int currentUsage = this.calculateCurrentUsage(warehouseId, sectionNumber);
    SectionPK sectionPK = new SectionPK(warehouseId, sectionNumber);
    Optional<Section> section = sectionRepo.findById(sectionPK);
    if (!section.isPresent())
      throw new ResourceNotFoundException("Section",
          String.format("[warehouseID: %d, sectionNumber: %d]", warehouseId, sectionNumber));
    return section.get().getCapacity() - currentUsage;
  }

  /*
   * calculate percentage capacity used
   */
  public double calculatePercentUsed(Integer warehouseId, Integer sectionNumber) {
    int currentUsage = calculateCurrentUsage(warehouseId, sectionNumber);
    SectionPK sectionPK = new SectionPK(warehouseId, sectionNumber);
    Optional<Section> section = sectionRepo.findById(sectionPK);
    if (!section.isPresent())
      throw new ResourceNotFoundException("Section",
          String.format("[warehouseID: %d, sectionNumber: %d]", warehouseId, sectionNumber));
    return (currentUsage * 100.0) / section.get().getCapacity();
  }

  /*
   * check if adding inventory would exceed capacity
   */
  public boolean hasCapacity(String itemSku, Integer warehouseId, Integer sectionNumber, Integer quantity) {
    Optional<Item> item = itemRepo.findById(itemSku);
    if (!item.isPresent())
      throw new ResourceNotFoundException("Item", itemSku);
    return calculateRemainingCapacity(warehouseId, sectionNumber) >= (item.get().getVolume() * quantity);
  }
}
