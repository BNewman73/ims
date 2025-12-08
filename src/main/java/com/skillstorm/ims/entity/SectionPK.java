package com.skillstorm.ims.entity;

import java.io.Serializable;

public class SectionPK implements Serializable {
  private Integer warehouseId;
  private Integer sectionNumber;

  public SectionPK() {
  }

  public SectionPK(Integer warehouseId, Integer sectionNumber) {
    this.warehouseId = warehouseId;
    this.sectionNumber = sectionNumber;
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
    return "[warehouseId: " + warehouseId + ", sectionNumber: " + sectionNumber + "]";
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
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
    SectionPK other = (SectionPK) obj;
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
