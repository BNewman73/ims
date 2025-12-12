package com.skillstorm.ims.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "item")
public class Item {

  @Id
  @Column(length = 100)
  private String sku;

  @Column(nullable = false)
  private String name;

  @Column(columnDefinition = "TEXT")
  private String description;

  @Column(nullable = false)
  private Integer volume;

  public Item() {
  }

  public Item(String sku, String name, String description, Integer volume) {
    this.sku = sku;
    this.name = name;
    this.description = description;
    this.volume = volume;
  }

  // Getters and Setters
  public String getSku() {
    return sku;
  }

  public void setSku(String sku) {
    this.sku = sku;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public Integer getVolume() {
    return volume;
  }

  public void setVolume(Integer volume) {
    this.volume = volume;
  }

  @Override
  public String toString() {
    return "Item [sku=" + sku + ", name=" + name + ", description=" + description + ", volume=" + volume + "]";
  }

}