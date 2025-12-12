package com.skillstorm.ims.dto;

public class SectionWithUsageDTO {
  private Integer warehouseId;
  private Integer sectionNumber;
  private Integer capacity;
  private Integer currentUsage;
  private Integer remainingCapacity;
  private Double percentUsed;

  public SectionWithUsageDTO() {
  }

  public SectionWithUsageDTO(Integer warehouseId, Integer sectionNumber,
      Integer capacity, Integer currentUsage,
      Integer remainingCapacity, Double percentUsed) {
    this.warehouseId = warehouseId;
    this.sectionNumber = sectionNumber;
    this.capacity = capacity;
    this.currentUsage = currentUsage;
    this.remainingCapacity = remainingCapacity;
    this.percentUsed = percentUsed;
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

  public Integer getCurrentUsage() {
    return currentUsage;
  }

  public void setCurrentUsage(Integer currentUsage) {
    this.currentUsage = currentUsage;
  }

  public Integer getRemainingCapacity() {
    return remainingCapacity;
  }

  public void setRemainingCapacity(Integer remainingCapacity) {
    this.remainingCapacity = remainingCapacity;
  }

  public Double getPercentUsed() {
    return percentUsed;
  }

  public void setPercentUsed(Double percentUsed) {
    this.percentUsed = percentUsed;
  }
}
