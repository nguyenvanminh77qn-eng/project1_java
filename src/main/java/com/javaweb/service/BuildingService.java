package com.javaweb.service;

import java.util.List;

import java.util.Map;


import com.javaweb.model.BuildingDTO;
import com.javaweb.model.BuildingRequestDTO;


public interface BuildingService {
	List<BuildingDTO> findAll(Map<String,Object>params,List<String> typeCode );
	void addBuilding(BuildingRequestDTO buildingRequestDTO);
	void deleteById(String id);
	void updateBuilding(BuildingRequestDTO building);
}
