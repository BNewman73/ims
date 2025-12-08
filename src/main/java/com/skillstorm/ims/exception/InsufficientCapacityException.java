package com.skillstorm.ims.exception;

public class InsufficientCapacityException extends RuntimeException {
  private final Integer sectionCapacity;
  private final Integer currentUsage;
  private final Integer requestedVolume;

  public InsufficientCapacityException(String message, Integer sectionCapacity, Integer currentUsage,
      Integer requestedVolume) {
    super(message);
    this.sectionCapacity = sectionCapacity;
    this.currentUsage = currentUsage;
    this.requestedVolume = requestedVolume;
  }

  public Integer getSectionCapacity() {
    return sectionCapacity;
  }

  public Integer getCurrentUsage() {
    return currentUsage;
  }

  public Integer getRequestedVolume() {
    return requestedVolume;
  }

  public Integer getRemainingCapacity() {
    return sectionCapacity - currentUsage;
  }

  public Integer getExcessVolume() {
    return (currentUsage + requestedVolume) - sectionCapacity;
  }
}
