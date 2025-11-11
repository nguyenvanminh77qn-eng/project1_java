package com.javaweb.converter;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.javaweb.builder.BuildingSearchBuilder;
import com.javaweb.utils.MapUtil;
@Component
public class BuildingSearchBuilderConverter {
	@Autowired
	private MapUtil mapUtil;
	
	public BuildingSearchBuilder toBuildingSearchBuilder(Map<String,Object> params, List<String> typeCode) {
		BuildingSearchBuilder buildingSearchBuilder = new BuildingSearchBuilder.Builder().setName(mapUtil.getObject(params, "name", String.class))
																						.setDistrictId(mapUtil.getObject(params, "districtId", String.class))
																						.setDirect(mapUtil.getObject(params, "direct", String.class))
																						.setNumberOfBaseMents(mapUtil.getObject(params, "numberOfBaseMents", Integer.class))
																						.setRentAreaFrom(mapUtil.getObject(params, "rentAreaFrom", Double.class))
																						.setRentAreaTo(mapUtil.getObject(params, "rentAreaTo", Double.class))
																						.setRank(mapUtil.getObject(params, "rank", Integer.class))
																						.setRentPriceFrom(mapUtil.getObject(params, "rentPriceForm", Double.class))
																						.setRentPriceTo(mapUtil.getObject(params, "rentPriceTo", Double.class))
																						.setRoad(mapUtil.getObject(params, "road", String.class))
																						.setWard(mapUtil.getObject(params, "ward", String.class))
																						.setTypeCode(typeCode)
																						.setUserId(mapUtil.getObject(params, "userId", String.class))
																						.build();
		return buildingSearchBuilder;
																				
	}
}
