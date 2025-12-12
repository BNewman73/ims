package com.skillstorm.ims.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skillstorm.ims.dto.SectionWithUsageDTO;
import com.skillstorm.ims.entity.Section;
import com.skillstorm.ims.entity.SectionPK;
import com.skillstorm.ims.service.CapacityService;
import com.skillstorm.ims.service.SectionService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/sections")
public class SectionController {
  private SectionService sectionService;
  private CapacityService capacityService;

  public SectionController(SectionService sectionService, CapacityService capacityService) {
    this.sectionService = sectionService;
    this.capacityService = capacityService;
  }

  @GetMapping
  public ResponseEntity<List<Section>> getAllSections() {
    List<Section> sections = sectionService.findAll();
    return new ResponseEntity<List<Section>>(sections, HttpStatus.OK);
  }

  @GetMapping("/{warehouseId}")
  public ResponseEntity<List<Section>> getSectionsByWarehouseId(@PathVariable Integer warehouseId) {
    List<Section> sections = sectionService.findByWarehouseId(warehouseId);
    return new ResponseEntity<List<Section>>(sections, HttpStatus.OK);
  }

  @GetMapping("/{warehouseId}/with-usage")
  public ResponseEntity<List<SectionWithUsageDTO>> getSectionsByWarehouseWithUsage(
      @PathVariable Integer warehouseId) {
    List<SectionWithUsageDTO> sections = sectionService.findByWarehouseIdWithUsage(warehouseId);
    return new ResponseEntity<>(sections, HttpStatus.OK);
  }

  @GetMapping("/{warehouseId}/{sectionNumber}")
  public ResponseEntity<Section> getSectionBySectionPK(@PathVariable Integer warehouseId,
      @PathVariable Integer sectionNumber) {
    SectionPK sectionPK = new SectionPK(warehouseId, sectionNumber);
    Section section = sectionService.findByPK(sectionPK);
    return new ResponseEntity<>(section, HttpStatus.OK);
  }

  @PostMapping
  public ResponseEntity<Section> createSection(@RequestBody Section section) {
    Section newSection = sectionService.saveSection(section);
    return new ResponseEntity<Section>(newSection, HttpStatus.CREATED);
  }

  @PutMapping("/{warehouseId}/{sectionNumber}")
  public ResponseEntity<Section> updateSection(@PathVariable Integer warehouseId, @PathVariable Integer sectionNumber,
      @RequestBody Section section) {
    section.setWarehouseId(warehouseId);
    section.setSectionNumber(sectionNumber);
    Section updatedSection = sectionService.updateSection(section);
    return new ResponseEntity<Section>(updatedSection, HttpStatus.OK);
  }

  @DeleteMapping("/{warehouseId}/{sectionNumber}")
  public ResponseEntity<Void> deleteSection(@PathVariable Integer warehouseId, @PathVariable Integer sectionNumber) {
    sectionService.deleteById(new SectionPK(warehouseId, sectionNumber));
    return new ResponseEntity<>(HttpStatus.OK);
  }

  // Temporary endpoint for testing capacity calculations
  @GetMapping("/{warehouseId}/{sectionNumber}/capacity")
  public ResponseEntity<Map<String, Object>> getSectionCapacityInfo(
      @PathVariable Integer warehouseId,
      @PathVariable Integer sectionNumber) {

    // int totalCapacity = capacityService.getSectionCapacityInfo(warehouseId,
    // sectionNumber);
    int currentUsage = capacityService.calculateCurrentUsage(warehouseId, sectionNumber);
    int remaining = capacityService.calculateRemainingCapacity(warehouseId, sectionNumber);
    double percentage = capacityService.calculatePercentUsed(warehouseId, sectionNumber);

    Map<String, Object> capacityInfo = new HashMap<>();
    // capacityInfo.put("totalCapacity", totalCapacity);
    capacityInfo.put("currentUsage", currentUsage);
    capacityInfo.put("remainingCapacity", remaining);
    capacityInfo.put("usagePercentage", percentage);

    return new ResponseEntity<>(capacityInfo, HttpStatus.OK);
  }
}
