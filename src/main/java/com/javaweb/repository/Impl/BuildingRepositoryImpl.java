package com.javaweb.repository.Impl;

import java.lang.reflect.Field;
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

import com.javaweb.builder.BuildingSearchBuilder;
import com.javaweb.repository.BuildingRepository;
import com.javaweb.repository.entity.BuildingEntity;
import com.javaweb.utils.ConnectionJDBCUtil;
import com.javaweb.utils.NumberUtil;
import com.javaweb.utils.StringUtil;

@Repository
public class BuildingRepositoryImpl implements BuildingRepository {

	private void joinTable(BuildingSearchBuilder buildingSearchBuilder, StringBuilder sql) {
		String userId =buildingSearchBuilder.getUserId();
		if(userId!=null) {
			sql.append(" INNER JOIN assignmentbuilding ON assignmentbuilding.building_id = b.id ");
		}
		if(buildingSearchBuilder.getTypeCode()!=null&&!buildingSearchBuilder.getTypeCode().isEmpty()) {
			sql.append(
					" INNER JOIN buildingrenttype ON buildingrenttype.building_id = b.id "+
				    "\nINNER JOIN renttype ON renttype.id = buildingrenttype.renttype_id"
			);
		}
		Double areaFrom = buildingSearchBuilder.getRentAreaFrom() ;
		Double areaTo = buildingSearchBuilder.getRentAreaTo();
		if(areaFrom!=null||areaTo!=null) {
			sql.append(" INNER JOIN rentarea ON rentarea.buildingId = b.id ");
		}
	}
	
	private void queryNormal(BuildingSearchBuilder buildingSearchBuilder, StringBuilder where) {

		try {
			Field[] fields = BuildingSearchBuilder.class.getDeclaredFields();
			for(Field item : fields) {
				item.setAccessible(true);
				String fieldName = item.getName();
				if(!fieldName.equals("userId")&&!fieldName.equals("typeCode")&&!fieldName.startsWith("rentPrice")&&!fieldName.startsWith("rentArea")) {
					Object value = item.get(buildingSearchBuilder);
					if(value!=null) {
						if(item.getType().getName().equals("java.lang.Integer")||item.getType().getName().equals("java.lang.Double")||item.getType().getName().equals("java.lang.Float")) {
							where.append(" AND b."+fieldName+" = "+value);
						}
						else if(item.getType().getName().equals("java.lang.String")) {
							where.append(" AND b."+fieldName+" LIKE '%"+value+"%' ");
						}
					}
				}
			}
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		//		for(Entry<String, Object> item : params.entrySet()) {
//			if(!item.getKey().equals("userId")&&!item.getKey().equals("typeCode")&&
//			   !item.getKey().startsWith("area")&&!item.getKey().startsWith("rentPrice")) {
//				String value = item.getValue().toString();
//				if(StringUtil.checkString(value)) {
//				if(NumberUtil.isNumber(value)) {
//					where.append(" AND b."+ item.getKey()+" = "+value);
//				}
//				else {
//					where.append(" AND b."+ item.getKey()+" LIKE '%"+ value+"%' ");
//				}
//				}
//			}
//		}
	}
	
	private void querySpecial(BuildingSearchBuilder buildingSearchBuilder, StringBuilder where) {
		String userId = buildingSearchBuilder.getUserId();
		if(userId!=null) {
			where.append(" AND assignmentbuilding.user_id = "+userId);
		}
		
		Double rentAreaFrom = buildingSearchBuilder.getRentAreaFrom() ;
		Double rentAreaTo = buildingSearchBuilder.getRentAreaTo();
		if(rentAreaFrom != null) {
			where.append(" AND rentarea.value >= "+ rentAreaFrom);
		}
		if(rentAreaTo !=null) {
			where.append(" AND rentarea.value <= "+ rentAreaTo);
		}
		Double rentPriceFrom = buildingSearchBuilder.getRentPriceFrom();
		Double rentPriceTo = buildingSearchBuilder.getRentAreaTo();
		if(rentPriceFrom != null) {
			where.append(" AND b.rentPrice >= "+ rentPriceFrom);
		}
		if(rentPriceTo != null) {
			where.append(" AND b.rentPrice <= "+ rentPriceTo);
		}
		
		if(buildingSearchBuilder.getTypeCode()!=null&&!buildingSearchBuilder.getTypeCode().isEmpty()) {
			where.append(" AND(");
			String listTypeCode = buildingSearchBuilder.getTypeCode().stream().map(it->" renttype.code LIKE '%" + it + "%' ").collect(Collectors.joining(" OR "));
			where.append(listTypeCode);
			where.append(") ");
		}
		
}
	@Override
	public List<BuildingEntity> findAll(BuildingSearchBuilder buildingSearchBuilder) {
		StringBuilder sql = new StringBuilder("SELECT b.id, b.name,b.districtId,b.ward,b.road,b.numberOfBaseMents,b.floorArea,b.rentPrice, "+
				"b.managerName,b.managerPhone,b.serviceFee,b.brokerageFee "+
				"\nFROM building b "
				);
		joinTable(buildingSearchBuilder, sql);
		StringBuilder where = new StringBuilder(" WHERE 1=1 ");
		queryNormal(buildingSearchBuilder, where);
		querySpecial(buildingSearchBuilder, where);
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
				building.setDistrictId(result.getString("districtId"));
				building.setWard(result.getNString("ward"));
				building.setRoad(result.getNString("road"));
				building.setNumberOfBaseMents(result.getInt("numberOfBaseMents"));
				building.setFloorArea(result.getDouble("floorArea"));
				building.setRentPrice(result.getDouble("rentPrice"));
				building.setManagerName(result.getNString("managerName"));
				building.setManagerPhone(result.getString("managerPhone"));
				building.setServiceFee(result.getDouble("serviceFee"));
				building.setBrokerageFee(result.getDouble("brokerageFee"));
				list.add(building);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
}
