package com.javaweb.repository.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="district")
public class DistrictEntity {
	@Id
	private String id;
	@Column(name="code")
	private String code;
	@Column(name="name")
	private String name;
	
	@OneToMany(mappedBy = "districtEntity",fetch = FetchType.LAZY)
	private List<BuildingEntity> listBuilding = new ArrayList<>();
	
	
	public List<BuildingEntity> getListBuilding() {
		return listBuilding;
	}
	public void setListBuilding(List<BuildingEntity> listBuilding) {
		this.listBuilding = listBuilding;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
}
