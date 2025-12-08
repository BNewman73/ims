package com.skillstorm.ims.service;

import com.skillstorm.ims.entity.Item;
import com.skillstorm.ims.exception.DuplicateResourceException;
import com.skillstorm.ims.exception.ResourceNotFoundException;
import com.skillstorm.ims.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {

  private final ItemRepository itemRepository;

  public ItemService(ItemRepository itemRepository) {
    this.itemRepository = itemRepository;
  }

  public List<Item> findAll() {
    return itemRepository.findAll();
  }

  public Item findBySku(String sku) {
    Optional<Item> item = itemRepository.findById(sku);
    if (!item.isPresent())
      throw new ResourceNotFoundException("Item", sku);
    return item.get();
  }

  public Item create(Item item) {
    throwIfPresent(item.getSku());
    return itemRepository.save(item);
  }

  public Item update(Item item) {
    throwIfAbsent(item.getSku());
    return itemRepository.save(item);
  }

  public void deleteBySku(String sku) {
    throwIfAbsent(sku);
    itemRepository.deleteById(sku);
  }

  private void throwIfAbsent(String sku) {
    if (!itemRepository.findById(sku).isPresent())
      throw new ResourceNotFoundException("Item", sku);
  }

  private void throwIfPresent(String sku) {
    if (itemRepository.findById(sku).isPresent())
      throw new DuplicateResourceException("Item", sku);
  }
}
