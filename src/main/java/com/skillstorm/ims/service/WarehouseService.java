package com.skillstorm.ims.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.skillstorm.ims.entity.Warehouse;
import com.skillstorm.ims.exception.DuplicateResourceException;
import com.skillstorm.ims.exception.ResourceNotFoundException;
import com.skillstorm.ims.repository.WarehouseRepository;

@Service
public class WarehouseService {
  private final WarehouseRepository warehouseRepository;

  public WarehouseService(WarehouseRepository warehouseRepository) {
    this.warehouseRepository = warehouseRepository;
  }

  public List<Warehouse> findAll() {
    return warehouseRepository.findAll();
  }

  public Warehouse findById(Integer id) {
    Optional<Warehouse> warehouse = warehouseRepository.findById(id);
    if (!warehouse.isPresent())
      throw new ResourceNotFoundException("Warehouse", id.toString());
    return warehouse.get();
  }

  public Warehouse create(Warehouse warehouse) {
    throwIfPresent(warehouse.getId());
    return warehouseRepository.save(warehouse);
  }

  public Warehouse update(Warehouse warehouse) {
    throwIfAbsent(warehouse.getId());
    return warehouseRepository.save(warehouse);
  }

  public void deleteById(Integer id) {
    throwIfAbsent(id);
    warehouseRepository.deleteById(id);
  }

  private void throwIfPresent(Integer id) throws DuplicateResourceException {
    if (warehouseRepository.findById(id).isPresent())
      throw new DuplicateResourceException("Warehouse", id.toString());
  }

  private void throwIfAbsent(Integer id) throws ResourceNotFoundException {
    if (!warehouseRepository.findById(id).isPresent())
      throw new ResourceNotFoundException("Warehouse", id.toString());
  }
}