package com.skillstorm.ims.exception;

public class DuplicateResourceException extends RuntimeException {
  private final String resourceType;
  private final String resourceId;

  public DuplicateResourceException(String resourceType, String resourceId) {
    super(String.format("%s already exists with id: %s", resourceType, resourceId));
    this.resourceType = resourceType;
    this.resourceId = resourceId;
  }

  public String getResourceType() {
    return resourceType;
  }

  public String getResourceId() {
    return resourceId;
  }

}
