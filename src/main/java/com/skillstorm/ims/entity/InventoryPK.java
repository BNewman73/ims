package com.skillstorm.ims.entity;

import java.io.Serializable;

public class InventoryPK implements Serializable {
  private String itemSku;
  private Integer warehouseId;
  private Integer sectionNumber;

  public InventoryPK() {
  }

  public InventoryPK(String itemSku, Integer warehouseId, Integer sectionNumber) {
    this.itemSku = itemSku;
    this.warehouseId = warehouseId;
    this.sectionNumber = sectionNumber;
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

  public String toString() {
    return "[itemSku: " + itemSku + ", warehouseId: " + warehouseId + ", sectionNumber: " + sectionNumber + "]";
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((itemSku == null) ? 0 : itemSku.hashCode());
    result = prime * result + ((warehouseId == null) ? 0 : warehouseId.hashCode());
    result = prime * result + ((sectionNumber == null) ? 0 : sectionNumber.hashCode());
    return result;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj)
      return true;
    if (obj == null)
      return false;
    if (getClass() != obj.getClass())
      return false;
    InventoryPK other = (InventoryPK) obj;
    if (itemSku == null) {
      if (other.itemSku != null)
        return false;
    } else if (!itemSku.equals(other.itemSku))
      return false;
    if (warehouseId == null) {
      if (other.warehouseId != null)
        return false;
    } else if (!warehouseId.equals(other.warehouseId))
      return false;
    if (sectionNumber == null) {
      if (other.sectionNumber != null)
        return false;
    } else if (!sectionNumber.equals(other.sectionNumber))
      return false;
    return true;
  }

}
