package com.javaweb.repository;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.RequestParam;

import com.javaweb.builder.BuildingSearchBuilder;
import com.javaweb.model.BuildingRequestDTO;
import com.javaweb.repository.entity.BuildingEntity;


public interface BuildingRepository {
	List<BuildingEntity> findAll(BuildingSearchBuilder buildingSearchBuilder );
	void addBuilding(BuildingRequestDTO buildingRequestDTO);
	void deleteById(String id);
	void updateBuilding(BuildingRequestDTO building);
}
