package com.javaweb.repository.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "building")
public class BuildingEntity {
	@Id
	private String id;

	@Column(name = "name")
	private String name;

	@ManyToOne
	@JoinColumn(name = "districtId")
	private DistrictEntity districtEntity;

	@OneToMany(mappedBy = "building", fetch = FetchType.LAZY)
	private List<RentAreaEntity> listArea = new ArrayList<>();

	@Column(name = "ward")
	private String ward;

	@Column(name = "road")
	private String road;

	@Column(name = "structure")
	private String structure;

	@Column(name = "numberOfBaseMents")
	private Integer numberOfBaseMents;

	public List<RentAreaEntity> getListArea() {
		return listArea;
	}

	public void setListArea(List<RentAreaEntity> listArea) {
		this.listArea = listArea;
	}

	@Column(name = "floorArea")
	private Double floorArea;

	@Column(name = "direct")
	private String direct;

	@Column(name = "ranking")
	private Integer rank;

	@Column(name = "rentPrice")
	private Double rentPrice;

	@Column(name = "priceDespcription")
	private String priceDespcription;

	@Column(name = "serviceFee")
	private Double serviceFee;

	@Column(name = "carFee")
	private Double carFee;

	@Column(name = "overtimeFee")
	private Double overtimeFee;

	@Column(name = "electricityBill")
	private Double electricityBill;

	@Column(name = "deposit")
	private Double deposit;

	@Column(name = "payment")
	private Double payment;

	@Column(name = "rentalPeriod")
	private Integer rentalPeriod;
	
	@Column(name = "decoratingTime")
	private Date decoratingTime;
	
	@Column(name = "managerName")
	private String managerName;

	@Column(name = "managerPhone")
	private String managerPhone;

	@Column(name = "brokerageFee")
	private Double brokerageFee;

	@Column(name = "note")
	private String note;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public DistrictEntity getDistrictEntity() {
		return districtEntity;
	}

	public void setDistrictEntity(DistrictEntity districtEntity) {
		this.districtEntity = districtEntity;
	}

	public String getWard() {
		return ward;
	}

	public void setWard(String ward) {
		this.ward = ward;
	}

	public String getRoad() {
		return road;
	}

	public void setRoad(String road) {
		this.road = road;
	}

	public String getStructure() {
		return structure;
	}

	public void setStructure(String structure) {
		this.structure = structure;
	}

	public Integer getNumberOfBaseMents() {
		return numberOfBaseMents;
	}

	public void setNumberOfBaseMents(Integer numberOfBaseMents) {
		this.numberOfBaseMents = numberOfBaseMents;
	}

	public Double getFloorArea() {
		return floorArea;
	}

	public void setFloorArea(Double floorArea) {
		this.floorArea = floorArea;
	}

	public String getDirect() {
		return direct;
	}

	public void setDirect(String direct) {
		this.direct = direct;
	}

	public Integer getRank() {
		return rank;
	}

	public void setRank(Integer rank) {
		this.rank = rank;
	}

	public Double getRentPrice() {
		return rentPrice;
	}

	public void setRentPrice(Double rentPrice) {
		this.rentPrice = rentPrice;
	}

	public String getPriceDespcription() {
		return priceDespcription;
	}

	public void setPriceDespcription(String priceDespcription) {
		this.priceDespcription = priceDespcription;
	}

	public Double getServiceFee() {
		return serviceFee;
	}

	public void setServiceFee(Double serviceFee) {
		this.serviceFee = serviceFee;
	}

	public Double getCarFee() {
		return carFee;
	}

	public void setCarFee(Double carFee) {
		this.carFee = carFee;
	}

	public Double getOvertimeFee() {
		return overtimeFee;
	}

	public void setOvertimeFee(Double overtimeFee) {
		this.overtimeFee = overtimeFee;
	}

	public Double getElectricityBill() {
		return electricityBill;
	}

	public void setElectricityBill(Double electricityBill) {
		this.electricityBill = electricityBill;
	}

	public Double getDeposit() {
		return deposit;
	}

	public void setDeposit(Double deposit) {
		this.deposit = deposit;
	}

	public Double getPayment() {
		return payment;
	}

	public void setPayment(Double payment) {
		this.payment = payment;
	}

	public Integer getRentalPeriod() {
		return rentalPeriod;
	}

	public void setRentalPeriod(Integer rentalPeriod) {
		this.rentalPeriod = rentalPeriod;
	}

	public Date getDecoratingTime() {
		return decoratingTime;
	}

	public void setDecoratingTime(Date decoratingTime) {
		this.decoratingTime = decoratingTime;
	}

	public String getManagerName() {
		return managerName;
	}

	public void setManagerName(String managerName) {
		this.managerName = managerName;
	}

	public String getManagerPhone() {
		return managerPhone;
	}

	public void setManagerPhone(String managerPhone) {
		this.managerPhone = managerPhone;
	}

	public Double getBrokerageFee() {
		return brokerageFee;
	}

	public void setBrokerageFee(Double brokerageFee) {
		this.brokerageFee = brokerageFee;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

}
