package com.javaweb.model;

public class BuildingRequestDTO {
	private String id;
	private String name;
	private String districtId;
	private Integer numberOfBaseMents;
	private String road;
	private String ward;
	private Double rentPrice;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDistrictId() {
		return districtId;
	}

	public void setDistrictId(String districtId) {
		this.districtId = districtId;
	}

	public Integer getNumberOfBaseMents() {
		return numberOfBaseMents;
	}

	public void setNumberOfBaseMents(Integer numberOfBaseMents) {
		this.numberOfBaseMents = numberOfBaseMents;
	}

	public String getRoad() {
		return road;
	}

	public void setRoad(String road) {
		this.road = road;
	}

	public String getWard() {
		return ward;
	}

	public void setWard(String ward) {
		this.ward = ward;
	}

	public Double getRentPrice() {
		return rentPrice;
	}

	public void setRentPrice(Double rentPrice) {
		this.rentPrice = rentPrice;
	}
	
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}


}
