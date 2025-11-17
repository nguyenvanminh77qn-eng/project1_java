package com.javaweb.repository.Impl;

import java.lang.reflect.Field;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.javaweb.builder.BuildingSearchBuilder;
import com.javaweb.model.BuildingRequestDTO;
import com.javaweb.repository.BuildingRepository;
import com.javaweb.repository.entity.BuildingEntity;
import com.javaweb.repository.entity.DistrictEntity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;

@Repository
public class BuildingRepositoryImpl implements BuildingRepository {

	private void joinTable(BuildingSearchBuilder buildingSearchBuilder, StringBuilder sql) {
		String userId = buildingSearchBuilder.getUserId();
		if (userId != null) {
			sql.append(" INNER JOIN assignmentbuilding ON assignmentbuilding.building_id = b.id ");
		}
		if (buildingSearchBuilder.getTypeCode() != null && !buildingSearchBuilder.getTypeCode().isEmpty()) {
			sql.append(" INNER JOIN buildingrenttype ON buildingrenttype.building_id = b.id "
					+ "\nINNER JOIN renttype ON renttype.id = buildingrenttype.renttype_id");
		}
		Double areaFrom = buildingSearchBuilder.getRentAreaFrom();
		Double areaTo = buildingSearchBuilder.getRentAreaTo();
		if (areaFrom != null || areaTo != null) {
			sql.append(" INNER JOIN rentarea ON rentarea.buildingId = b.id ");
		}
	}

	private void queryNormal(BuildingSearchBuilder buildingSearchBuilder, StringBuilder where) {

		try {
			Field[] fields = BuildingSearchBuilder.class.getDeclaredFields();
			for (Field item : fields) {
				item.setAccessible(true);
				String fieldName = item.getName();
				if (!fieldName.equals("userId") && !fieldName.equals("typeCode") && !fieldName.startsWith("rentPrice")
						&& !fieldName.startsWith("rentArea")) {
					Object value = item.get(buildingSearchBuilder);
					if (value != null) {
						if (item.getType().getName().equals("java.lang.Integer")
								|| item.getType().getName().equals("java.lang.Double")
								|| item.getType().getName().equals("java.lang.Float")) {
							where.append(" AND b." + fieldName + " = " + value);
						} else if (item.getType().getName().equals("java.lang.String")) {
							where.append(" AND b." + fieldName + " LIKE '%" + value + "%' ");
						}
					}
				}
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		// for(Entry<String, Object> item : params.entrySet()) {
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
		if (userId != null) {
			where.append(" AND assignmentbuilding.user_id = " + userId);
		}

		Double rentAreaFrom = buildingSearchBuilder.getRentAreaFrom();
		Double rentAreaTo = buildingSearchBuilder.getRentAreaTo();
		if (rentAreaFrom != null) {
			where.append(" AND rentarea.value >= " + rentAreaFrom);
		}
		if (rentAreaTo != null) {
			where.append(" AND rentarea.value <= " + rentAreaTo);
		}
		Double rentPriceFrom = buildingSearchBuilder.getRentPriceFrom();
		Double rentPriceTo = buildingSearchBuilder.getRentAreaTo();
		if (rentPriceFrom != null) {
			where.append(" AND b.rentPrice >= " + rentPriceFrom);
		}
		if (rentPriceTo != null) {
			where.append(" AND b.rentPrice <= " + rentPriceTo);
		}

		if (buildingSearchBuilder.getTypeCode() != null && !buildingSearchBuilder.getTypeCode().isEmpty()) {
			where.append(" AND(");
			String listTypeCode = buildingSearchBuilder.getTypeCode().stream()
					.map(it -> " renttype.code LIKE '%" + it + "%' ").collect(Collectors.joining(" OR "));
			where.append(listTypeCode);
			where.append(") ");
		}

	}

	@PersistenceContext
	private EntityManager entityManager;

	@Override
	public List<BuildingEntity> findAll(BuildingSearchBuilder buildingSearchBuilder) {
		StringBuilder sql = new StringBuilder("SELECT b.* FROM building b ");
		joinTable(buildingSearchBuilder, sql);
		StringBuilder where = new StringBuilder(" WHERE 1=1 ");
		queryNormal(buildingSearchBuilder, where);
		querySpecial(buildingSearchBuilder, where);
		sql.append(where);
		sql.append(" GROUP BY b.id");
		Query query = entityManager.createNativeQuery(sql.toString(), BuildingEntity.class);
		return query.getResultList();
	}

	@Override
	@Transactional
	public void addBuilding(BuildingRequestDTO buildingRequestDTO) {
		BuildingEntity buildingEntity = new BuildingEntity();
		buildingEntity.setName(buildingRequestDTO.getName());
		buildingEntity.setNumberOfBaseMents(buildingRequestDTO.getNumberOfBaseMents());
		buildingEntity.setRoad(buildingRequestDTO.getRoad());
		buildingEntity.setWard(buildingRequestDTO.getWard());
		buildingEntity.setRentPrice(buildingRequestDTO.getRentPrice());
		DistrictEntity districtEntity = new DistrictEntity();
		districtEntity.setId(buildingRequestDTO.getDistrictId());
		buildingEntity.setDistrictEntity(districtEntity);
		buildingEntity.setId(buildingRequestDTO.getId());
		entityManager.persist(buildingEntity);
	}

	@Override
	@Transactional
	public void deleteById(String id) {
		BuildingEntity buildingEntity = entityManager.find(BuildingEntity.class, id);
		entityManager.remove(buildingEntity);
		
	}

	@Autowired
	private ModelMapper modelMapper;
	
	@Override
	@Transactional
	public void updateBuilding(BuildingRequestDTO building) {
		BuildingEntity buildingEntity = modelMapper.map(building,BuildingEntity.class);
		entityManager.merge(buildingEntity);
	}
}
