package com.skillstorm.ims.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skillstorm.ims.entity.Inventory;
import com.skillstorm.ims.entity.InventoryPK;
import com.skillstorm.ims.service.InventoryService;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {
  private InventoryService is;

  public InventoryController(InventoryService is) {
    this.is = is;
  }

  @GetMapping
  public ResponseEntity<List<Inventory>> getAllInventory() {
    List<Inventory> inventory = is.findAll();
    return new ResponseEntity<List<Inventory>>(inventory, HttpStatus.OK);
  }

  @GetMapping("/item/{itemSku}")
  public ResponseEntity<List<Inventory>> getByItemSku(@PathVariable String itemSku) {
    List<Inventory> inventory = is.findByItemSku(itemSku);
    if (inventory.isEmpty())
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    return new ResponseEntity<>(inventory, HttpStatus.OK);
  }

  @GetMapping("/warehouse/{warehouseId}")
  public ResponseEntity<List<Inventory>> getByWarehouseId(@PathVariable Integer warehouseId) {
    List<Inventory> inventory = is.findByWarehouseId(warehouseId);
    if (inventory.isEmpty())
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    return new ResponseEntity<>(inventory, HttpStatus.OK);
  }

  @GetMapping("/{warehouseId}/{sectionNumber}")
  public ResponseEntity<List<Inventory>> getBySectionPK(@PathVariable Integer warehouseId,
      @PathVariable Integer sectionNumber) {
    List<Inventory> inventory = is.findBySectionPK(warehouseId, sectionNumber);
    return new ResponseEntity<>(inventory, HttpStatus.OK);
  }

  @GetMapping("/{itemSku}/{warehouseId}/{sectionNumber}")
  public ResponseEntity<Inventory> getByPK(@PathVariable String itemSku, @PathVariable Integer warehouseId,
      @PathVariable Integer sectionNumber) {
    Inventory inventory = is.findByPK(new InventoryPK(itemSku, warehouseId, sectionNumber));
    return new ResponseEntity<>(inventory, HttpStatus.OK);
  }

  // receive post request
  @PostMapping
  public ResponseEntity<Inventory> post(@RequestBody Inventory inventory) {
    // call inventory service
    Inventory createdInventory = is.create(inventory);
    // create and return our response
    return new ResponseEntity<>(createdInventory, HttpStatus.CREATED);
  }

  @DeleteMapping("/{itemSku}/{warehouseId}/{sectionNumber}")
  public ResponseEntity<Void> delete(@PathVariable String itemSku, @PathVariable Integer warehouseId,
      @PathVariable Integer sectionNumber) {
    is.delete(itemSku, warehouseId, sectionNumber);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }

  @PutMapping("/{itemSku}/{warehouseId}/{sectionNumber}")
  public ResponseEntity<Inventory> put(@PathVariable String itemSku, @PathVariable Integer warehouseId,
      @PathVariable Integer sectionNumber, @RequestBody Inventory inventory) {
    inventory.setItemSku(itemSku);
    inventory.setWarehouseId(warehouseId);
    inventory.setSectionNumber(sectionNumber);
    Inventory updatedInventory = is.update(inventory);
    return new ResponseEntity<>(updatedInventory, HttpStatus.OK);
  }
}
