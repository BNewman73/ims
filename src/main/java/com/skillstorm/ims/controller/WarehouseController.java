package com.skillstorm.ims.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skillstorm.ims.entity.Warehouse;
import com.skillstorm.ims.service.WarehouseService;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/warehouses")
public class WarehouseController {
  private final WarehouseService warehouseService;

  public WarehouseController(WarehouseService warehouseService) {
    this.warehouseService = warehouseService;
  }

  // GET all warehouses (/api/warehouses)
  @GetMapping()
  public ResponseEntity<List<Warehouse>> getAllWarehouses() {
    List<Warehouse> warehouses = warehouseService.findAll();
    return new ResponseEntity<>(warehouses, HttpStatus.OK);
  }

  // GET warehouse by ID
  @GetMapping("/{id}")
  public ResponseEntity<Warehouse> getWarehouseById(@PathVariable Integer id) {
    Warehouse warehouse = warehouseService.findById(id);
    return new ResponseEntity<>(warehouse, HttpStatus.OK);
  }

  // POST new warehouse
  @PostMapping
  public ResponseEntity<Warehouse> createWarehouse(@RequestBody Warehouse warehouse) {
    Warehouse newWarehouse = warehouseService.create(warehouse);
    return new ResponseEntity<>(newWarehouse, HttpStatus.CREATED);
  }

  // DELETE existing warehouse
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteWarehouse(@PathVariable Integer id) {
    warehouseService.deleteById(id);
    return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
  }

  // PUT update existing warehouse
  @PutMapping("/{id}")
  public ResponseEntity<Warehouse> updateWarehouse(@PathVariable Integer id,
      @RequestBody Warehouse warehouse) {
    warehouse.setId(id);
    Warehouse updatedWarehouse = warehouseService.update(warehouse);
    return new ResponseEntity<>(updatedWarehouse, HttpStatus.NO_CONTENT);
  }
}
