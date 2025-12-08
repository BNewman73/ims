package com.skillstorm.ims.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;

@IdClass(SectionPK.class)
@Entity
public class Section {
  @Id
  @Column(name = "warehouse_id") // name of table in db
  private Integer warehouseId; // must match field in SectionPK

  @Id
  @Column(name = "section_number")
  private Integer sectionNumber;

  @Column(nullable = false)
  private Integer capacity;

  public Section() {
  }

  public Section(Integer warehouseId, Integer sectionNumber, Integer capacity) {
    this.warehouseId = warehouseId;
    this.sectionNumber = sectionNumber;
    this.capacity = capacity;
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

  public Integer getCapacity() {
    return capacity;
  }

  public void setCapacity(Integer capacity) {
    this.capacity = capacity;
  }

  @Override
  public String toString() {
    return "Section [warehouseId=" + warehouseId + ", sectionNumber=" + sectionNumber + ", capacity=" + capacity
        + "]";
  }

}
