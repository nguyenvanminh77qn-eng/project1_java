package com.javaweb.repository.Impl;

import java.sql.Connection;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.javaweb.repository.BuildingRepository;
import com.javaweb.repository.entity.BuildingEntity;
import com.javaweb.utils.ConnectionJDBCUtil;
import com.javaweb.utils.NumberUtil;
import com.javaweb.utils.StringUtil;

@Repository
public class BuildingRepositoryImpl implements BuildingRepository {

	private void joinTable(Map<String,Object>params,List<String> typeCode, StringBuilder sql) {
		String userId = (String)params.get("userId");
		if(StringUtil.checkString(userId)) {
			sql.append(" INNER JOIN assignmentbuilding ON assignmentbuilding.building_id = b.id ");
		}
		if(typeCode!=null&&!typeCode.isEmpty()) {
			sql.append(
					" INNER JOIN buildingrenttype ON buildingrenttype.building_id = b.id "+
				    "\nINNER JOIN renttype ON renttype.id = buildingrenttype.renttype_id"
			);
		}
		String areaFrom = (String)params.get("areaFrom");
		String areaTo = (String)params.get("areaTo");
		if(StringUtil.checkString(areaFrom)||StringUtil.checkString(areaTo)) {
			sql.append(" INNER JOIN rentarea ON rentarea.building_id = b.id ");
		}
	}
	
	private void queryNormal(Map<String,Object>params,List<String> typeCode, StringBuilder where) {
		for(Entry<String, Object> item : params.entrySet()) {
			if(!item.getKey().equals("userId")&&!item.getKey().equals("typeCode")&&
			   !item.getKey().startsWith("area")&&!item.getKey().startsWith("rentPrice")) {
				String value = item.getValue().toString();
				if(StringUtil.checkString(value)) {
				if(NumberUtil.isNumber(value)) {
					where.append(" AND b."+ item.getKey()+" = "+value);
				}
				else {
					where.append(" AND b."+ item.getKey()+" LIKE '%"+ value+"%' ");
				}
				}
			}
		}
	}
	
	private void querySpecial(Map<String,Object>params,List<String> typeCode, StringBuilder where) {
		String userId = (String)params.get("userId");
		if(StringUtil.checkString(userId)) {
			where.append(" AND assignmentbuilding.user_id = "+userId);
		}
		
		String areaFrom = (String)params.get("areaFrom");
		String areaTo = (String)params.get("areaTo");
		if(StringUtil.checkString(areaFrom)) {
			where.append(" AND rentarea.value >= "+ areaFrom);
		}
		if(StringUtil.checkString(areaTo)) {
			where.append(" AND rentarea.value <= "+ areaTo);
		}
		String rentPriceFrom = (String)params.get("rentPriceFrom");
		String rentPriceTo = (String)params.get("rentPriceTo");
		if(StringUtil.checkString(rentPriceFrom)) {
			where.append(" AND b.rent_price >= "+ rentPriceFrom);
		}
		if(StringUtil.checkString(rentPriceTo)) {
			where.append(" AND b.rent_price <= "+ rentPriceTo);
		}
		
		if(typeCode!=null&&!typeCode.isEmpty()) {
			where.append(" AND(");
			String listTypeCode = typeCode.stream().map(it->" renttype.code LIKE '%" + it + "%' ").collect(Collectors.joining(" OR "));
			where.append(listTypeCode);
			where.append(") ");
		}
		
}
	
	@Override
	public List<BuildingEntity> findAll(Map<String,Object>params,List<String> typeCode) {
		StringBuilder sql = new StringBuilder("SELECT b.id, b.name,b.district_id,b.ward,b.road,b.numberOfBaseMents,b.floor_area,b.rent_price, "+
				"b.manager_name,b.manager_phone,b.service_fee,b.brokerage_fee "+
				"\nFROM building b "
				);
		joinTable(params, typeCode, sql);
		StringBuilder where = new StringBuilder(" WHERE 1=1 ");
		queryNormal(params, typeCode, where);
		querySpecial(params, typeCode, where);
		sql.append(where);
		sql.append(" GROUP BY b.id ");
		List<BuildingEntity> list = new ArrayList<>();
		try (Connection conn = ConnectionJDBCUtil.getConnection();
				Statement state = conn.createStatement();
				ResultSet result = state.executeQuery(sql.toString());) {
			while (result.next()) {
				BuildingEntity building = new BuildingEntity();
				building.setId(result.getString("id"));
				building.setName(result.getNString("name"));
				building.setDistrict_id(result.getString("district_id"));
				building.setWard(result.getNString("ward"));
				building.setRoad(result.getNString("road"));
				building.setNumberOfBaseMents(result.getInt("numberOfBaseMents"));
				building.setFloor_area(result.getDouble("floor_area"));
				building.setRent_price(result.getDouble("rent_price"));
				building.setManager_name(result.getNString("manager_name"));
				building.setManager_phone(result.getString("manager_phone"));
				building.setService_fee(result.getDouble("service_fee"));
				building.setBrokerage_fee(result.getDouble("brokerage_fee"));
				list.add(building);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
}
