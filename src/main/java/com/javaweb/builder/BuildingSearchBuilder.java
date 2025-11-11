package com.javaweb.builder;

import java.util.List;

public class BuildingSearchBuilder {
	private String name;
	private String districtId;
	private String ward;
	private String road;
	private Integer numberOfBaseMents;
	private Double rentAreaFrom;
	private Double rentAreaTo;
	private String direct;
	private Integer rank;
	private Double rentPriceFrom;
	private Double rentPriceTo;
	private String userId;
	private List<String> typeCode;
	
	public String getUserId() {
		return userId;
	}

	public String getName() {
		return name;
	}

	public String getDistrictId() {
		return districtId;
	}

	public String getWard() {
		return ward;
	}

	public String getRoad() {
		return road;
	}

	public Integer getNumberOfBaseMents() {
		return numberOfBaseMents;
	}

	public Double getRentAreaFrom() {
		return rentAreaFrom;
	}

	public Double getRentAreaTo() {
		return rentAreaTo;
	}

	public String getDirect() {
		return direct;
	}

	public Integer getRank() {
		return rank;
	}

	public Double getRentPriceFrom() {
		return rentPriceFrom;
	}

	public Double getRentPriceTo() {
		return rentPriceTo;
	}

	public List<String> getTypeCode() {
		return typeCode;
	}

	private BuildingSearchBuilder(Builder builder) {
		this.name = builder.name;
		this.districtId = builder.districtId;
		this.ward = builder.ward;
		this.road = builder.road;
		this.direct = builder.direct;
		this.rentAreaFrom = builder.rentAreaFrom;
		this.rentAreaTo = builder.rentAreaTo;
		this.rentPriceFrom = builder.rentPriceFrom;
		this.rentPriceTo = builder.rentPriceTo;
		this.numberOfBaseMents = builder.numberOfBaseMents;
		this.typeCode = builder.typeCode;
		this.rank = builder.rank;
		this.userId = builder.userId;
	}

	public static class Builder {
		private String name;
		private String districtId;
		private String ward;
		private String road;
		private Integer numberOfBaseMents;
		private Double rentAreaFrom;
		private Double rentAreaTo;
		private String direct;
		private Integer rank;
		private Double rentPriceFrom;
		private Double rentPriceTo;
		private String userId;

		public Builder setUserId(String userId) {
			this.userId = userId;
			return this;
		}

		private List<String> typeCode;

		public Builder setName(String name) {
			this.name = name;
			return this;
		}

		public Builder setDistrictId(String districtId) {
			this.districtId = districtId;
			return this;
		}

		public Builder setWard(String ward) {
			this.ward = ward;
			return this;
		}

		public Builder setRoad(String road) {
			this.road = road;
			return this;
		}

		public Builder setNumberOfBaseMents(Integer numberOfBaseMents) {
			this.numberOfBaseMents = numberOfBaseMents;
			return this;
		}

		public Builder setRentAreaFrom(Double rentAreaFrom) {
			this.rentAreaFrom = rentAreaFrom;
			return this;
		}

		public Builder setRentAreaTo(Double rentAreaTo) {
			this.rentAreaTo = rentAreaTo;
			return this;
		}

		public Builder setDirect(String direct) {
			this.direct = direct;
			return this;
		}

		public Builder setRank(Integer rank) {
			this.rank = rank;
			return this;
		}

		public Builder setRentPriceFrom(Double rentPriceFrom) {
			this.rentPriceFrom = rentPriceFrom;
			return this;
		}

		public Builder setRentPriceTo(Double rentPriceTo) {
			return this;
		}

		public Builder setTypeCode(List<String> typeCode) {
			this.typeCode = typeCode;
			return this;
		}

		public BuildingSearchBuilder build() {
			return new BuildingSearchBuilder(this);
		}

	}
}
