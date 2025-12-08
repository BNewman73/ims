package com.skillstorm.ims.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;

@IdClass(InventoryPK.class)
@Entity
public class Inventory {
  @Id
  @Column(name = "item_sku")
  private String itemSku;

  @Id
  @Column(name = "warehouse_id")
  private Integer warehouseId;

  @Id
  @Column(name = "section_number")
  private Integer sectionNumber;

  @Column(nullable = false)
  private Integer quantity;

  public Inventory() {
  }

  public Inventory(String itemSku, Integer warehouseId, Integer sectionNumber, Integer quantity) {
    this.itemSku = itemSku;
    this.warehouseId = warehouseId;
    this.sectionNumber = sectionNumber;
    this.quantity = quantity;
  }

  public String getItemSku() {
    return itemSku;
  }

  public void setItemSku(String itemSku) {
    this.itemSku = itemSku;
  }

  public Integer getWarehouseId() {
    return warehouseId;
  }

  public void setWarehouseId(Integer warehouseId) {
    this.warehouseId = warehouseId;
  }

  public Integer getSectionNumber() {
    return sectionNumber;
  }

  public void setSectionNumber(Integer sectionNumber) {
    this.sectionNumber = sectionNumber;
  }

  public Integer getQuantity() {
    return quantity;
  }

  public void setQuantity(Integer quantity) {
    this.quantity = quantity;
  }

  @Override
  public String toString() {
    return "Inventory [itemSku=" + itemSku + ", warehouseId=" + warehouseId + ", sectionNumber=" + sectionNumber
        + ", quantity=" + quantity + "]";
  }

  public String pkToString() {
    return "[itemSku=" + itemSku + ", warehouseId=" + warehouseId + ", sectionNumber=" + sectionNumber + "]";
  }

}
