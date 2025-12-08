package com.skillstorm.ims.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.skillstorm.ims.entity.Section;
import com.skillstorm.ims.entity.SectionPK;
import com.skillstorm.ims.exception.DuplicateResourceException;
import com.skillstorm.ims.exception.ResourceNotFoundException;
import com.skillstorm.ims.repository.SectionRepository;

@Service
public class SectionService {
  private SectionRepository sectionRepository;

  public SectionService(SectionRepository sectionRepository) {
    this.sectionRepository = sectionRepository;
  }

  public List<Section> findAll() {
    return sectionRepository.findAll();
  }

  public List<Section> findByWarehouseId(Integer warehouseId) {
    List<Section> sections = sectionRepository.findByWarehouseId(warehouseId);
    if (sections.isEmpty())
      throw new ResourceNotFoundException("Section", "[warehouseId: " + warehouseId + "]");
    return sections;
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
