package com.javaweb.service.impl;

import java.util.ArrayList;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javaweb.builder.BuildingSearchBuilder;
import com.javaweb.converter.BuildingDTOConverter;
import com.javaweb.converter.BuildingSearchBuilderConverter;
import com.javaweb.model.BuildingDTO;
import com.javaweb.model.BuildingRequestDTO;
import com.javaweb.repository.BuildingRepository;
import com.javaweb.repository.DistrictRepository;
import com.javaweb.repository.RentAreaRepository;
import com.javaweb.repository.entity.BuildingEntity;
import com.javaweb.repository.entity.DistrictEntity;
import com.javaweb.repository.entity.RentAreaEntity;
import com.javaweb.service.BuildingService;
@Service
public class BuildingServiceImpl implements BuildingService{
	
	@Autowired
	private BuildingRepository buildingRepository;
	
	@Autowired
	private BuildingSearchBuilderConverter buildingSearchBuilderConverter;
	
	@Autowired
	private BuildingDTOConverter buildingDTOConverter;
	@Override
	public List<BuildingDTO> findAll(Map<String, Object> params, List<String> typeCode) {
		
		
		//BuildingSearchBuilderConverter
		BuildingSearchBuilder buildingSearchBuilder = buildingSearchBuilderConverter.toBuildingSearchBuilder(params, typeCode);
		List<BuildingDTO> list = new ArrayList<>();
		List<BuildingEntity> listBuilding = buildingRepository.findAll(buildingSearchBuilder);
		for(BuildingEntity item : listBuilding) {
			// ModelMapper
			BuildingDTO buildingDTO = buildingDTOConverter.toBuildingDTO(item);
			list.add(buildingDTO);
	}
		return list;
}
	@Override
	public void addBuilding(BuildingRequestDTO buildingRequestDTO) {
		// TODO Auto-generated method stub
		buildingRepository.addBuilding(buildingRequestDTO);
		
	}
	@Override
	public void deleteById(String id) {
		buildingRepository.deleteById(id);
		
	}
	@Override
	public void updateBuilding(BuildingRequestDTO building) {
		buildingRepository.updateBuilding(building);
		
	}
	}
