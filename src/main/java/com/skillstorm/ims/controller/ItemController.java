package com.skillstorm.ims.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skillstorm.ims.entity.Item;
import com.skillstorm.ims.service.ItemService;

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
@RequestMapping("/api/items")
public class ItemController {

  private ItemService itemService;

  public ItemController(ItemService itemService) {
    this.itemService = itemService;
  }

  // GET all items
  @GetMapping
  public ResponseEntity<List<Item>> getAllItems() {
    List<Item> items = itemService.findAll();
    return new ResponseEntity<>(items, HttpStatus.OK);
  }

  // GET item by sku
  @GetMapping("/{sku}")
  public ResponseEntity<Item> getItemBySku(@PathVariable String sku) {
    Item item = itemService.findBySku(sku);
    return new ResponseEntity<>(item, HttpStatus.OK);
  }

  // CREATE item
  @PostMapping
  public ResponseEntity<Item> createItem(@RequestBody Item item) {
    Item newItem = itemService.create(item);
    return new ResponseEntity<>(newItem, HttpStatus.CREATED);
  }

  // UPDATE item by sku
  @PutMapping("/{sku}")
  public ResponseEntity<Item> updateItem(@PathVariable String sku,
      @RequestBody Item item) {
    item.setSku(sku);
    Item updateditem = itemService.update(item);
    return new ResponseEntity<>(updateditem, HttpStatus.OK);
  }

  // DELETE item by sku
  @DeleteMapping("/{sku}")
  public ResponseEntity<Void> deleteItemBySku(@PathVariable String sku) {
    itemService.deleteBySku(sku);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }
}
