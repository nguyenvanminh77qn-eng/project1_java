package com.javaweb.service.impl;

import java.util.ArrayList;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javaweb.model.BuildingDTO;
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
	private DistrictRepository districtRepository;
	@Autowired
	private RentAreaRepository rentAreaRepository;
	@Autowired
	private ModelMapper modelMapper;
	@Override
	public List<BuildingDTO> findAll(Map<String, Object> params, List<String> typeCode) {
		// TODO Auto-generated method stub
		List<BuildingDTO> list = new ArrayList<>();
		List<BuildingEntity> listBuilding = buildingRepository.findAll(params, typeCode);
		for(BuildingEntity item : listBuilding) {
			// ModelMapper
			BuildingDTO building = modelMapper.map(item,BuildingDTO.class) ;
			
			DistrictEntity districtEntity = districtRepository.findNameById(item.getDistrictId());
			building.setAddress(item.getWard()+", "+item.getRoad()+", "+districtEntity.getName());
			List<RentAreaEntity> listRentArea = rentAreaRepository.findByBuildingId(item.getId());
			String areaResult = listRentArea.stream().map(it->it.getValue().toString()).collect(Collectors.joining(","));
			building.setRentArea(areaResult);
			list.add(building);
	}
		return list;
}
	}
