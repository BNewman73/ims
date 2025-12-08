package com.skillstorm.ims.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skillstorm.ims.entity.Section;
import com.skillstorm.ims.entity.SectionPK;

public interface SectionRepository extends JpaRepository<Section, SectionPK> {
  List<Section> findByWarehouseId(Integer warehouse_id);
}
