package com.skillstorm.ims.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.skillstorm.ims.dto.SectionWithUsageDTO;
import com.skillstorm.ims.entity.Section;
import com.skillstorm.ims.entity.SectionPK;
import com.skillstorm.ims.exception.DuplicateResourceException;
import com.skillstorm.ims.exception.ResourceNotFoundException;
import com.skillstorm.ims.repository.SectionRepository;

@Service
public class SectionService {
  private SectionRepository sectionRepository;
  private CapacityService capacityService;

  public SectionService(SectionRepository sectionRepository, CapacityService capacityService) {
    this.sectionRepository = sectionRepository;
    this.capacityService = capacityService;
  }

  public List<Section> findAll() {
    return sectionRepository.findAll();
  }

  public List<Section> findByWarehouseId(Integer warehouseId) {
    List<Section> sections = sectionRepository.findByWarehouseId(warehouseId);
    return sections;
  }

  public List<SectionWithUsageDTO> findByWarehouseIdWithUsage(Integer warehouseId) {
    List<Section> sections = sectionRepository.findByWarehouseId(warehouseId);
    List<SectionWithUsageDTO> sectionDTOs = new ArrayList<>();
    for (int i = 0; i < sections.size(); i++) {
      Section section = sections.get(i);
      int currentUsage = capacityService.calculateCurrentUsage(warehouseId, section.getSectionNumber());
      int remainingCapacity = capacityService.calculateRemainingCapacity(warehouseId, section.getSectionNumber());
      double percentUsed = capacityService.calculatePercentUsed(warehouseId, section.getSectionNumber());
      sectionDTOs.add(new SectionWithUsageDTO(warehouseId, section.getSectionNumber(), section.getCapacity(),
          currentUsage, remainingCapacity, percentUsed));
    }
    return sectionDTOs;
  }

  public Section findByPK(SectionPK sectionPK) {
    Optional<Section> section = sectionRepository.findById(sectionPK);
    if (!section.isPresent())
      throw new ResourceNotFoundException("Section", sectionPK.toString());
    return section.get();
  }

  public Section saveSection(Section section) {
    throwIfPresent(new SectionPK(section.getWarehouseId(), section.getSectionNumber()));
    return sectionRepository.save(section);
  }

  public Section updateSection(Section section) {
    throwIfAbsent(new SectionPK(section.getWarehouseId(), section.getSectionNumber()));
    return sectionRepository.save(section);
  }

  public void deleteById(SectionPK sectionPK) {
    throwIfAbsent(sectionPK);
    sectionRepository.deleteById(sectionPK);
  }

  public void throwIfAbsent(SectionPK sectionPK) {
    if (!sectionRepository.findById(sectionPK).isPresent())
      throw new ResourceNotFoundException("section", sectionPK.toString());
  }

  public void throwIfPresent(SectionPK sectionPK) {
    if (sectionRepository.findById(sectionPK).isPresent())
      throw new DuplicateResourceException("section", sectionPK.toString());
  }
}
