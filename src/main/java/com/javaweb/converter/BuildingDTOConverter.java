package com.javaweb.converter;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.javaweb.model.BuildingDTO;
import com.javaweb.repository.DistrictRepository;
import com.javaweb.repository.RentAreaRepository;
import com.javaweb.repository.entity.BuildingEntity;
import com.javaweb.repository.entity.DistrictEntity;
import com.javaweb.repository.entity.RentAreaEntity;
@Component
public class BuildingDTOConverter {
	
	@Autowired
	private DistrictRepository districtRepository;
	@Autowired
	private RentAreaRepository rentAreaRepository;
	@Autowired
	private ModelMapper modelMapper;
	
	public  BuildingDTO toBuildingDTO(BuildingEntity buildingEntity) {
		BuildingDTO building = modelMapper.map(buildingEntity,BuildingDTO.class) ;
		
		DistrictEntity districtEntity = districtRepository.findNameById(buildingEntity.getDistrictId());
		building.setAddress(buildingEntity.getWard()+", "+buildingEntity.getRoad()+", "+districtEntity.getName());
		List<RentAreaEntity> listRentArea = rentAreaRepository.findByBuildingId(buildingEntity.getId());
		String areaResult = listRentArea.stream().map(it->it.getValue().toString()).collect(Collectors.joining(","));
		building.setRentArea(areaResult);
		return building;
	}
}
