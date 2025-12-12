package com.skillstorm.ims.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skillstorm.ims.entity.Inventory;
import com.skillstorm.ims.entity.InventoryPK;
import java.util.List;

// inherits save method (among others)
// makes db query
// returns newly created inventory instance
@Repository
public interface InventoryRepository extends JpaRepository<Inventory, InventoryPK> {
  List<Inventory> findByItemSku(String itemSku);

  List<Inventory> findByWarehouseId(Integer warehouseId);

  List<Inventory> findByWarehouseIdAndSectionNumber(Integer warehouseId, Integer sectionNumber);
}
