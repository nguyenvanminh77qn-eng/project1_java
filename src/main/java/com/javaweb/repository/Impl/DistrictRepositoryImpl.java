package com.javaweb.repository.Impl;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.javaweb.repository.DistrictRepository;
import com.javaweb.repository.entity.DistrictEntity;
import com.javaweb.utils.ConnectionJDBCUtil;
@Repository
public class DistrictRepositoryImpl implements DistrictRepository {

	@Override
	public DistrictEntity findNameById(String id) {
		String sql ="SELECT * FROM district d WHERE d.id = '"+id+"' ;";
		DistrictEntity districtEntity = new DistrictEntity();
		try(Connection conn = ConnectionJDBCUtil.getConnection();
			Statement st = conn.createStatement();
			ResultSet result = st.executeQuery(sql))
		{
				while(result.next()) {
					districtEntity.setId(result.getString("id"));
					districtEntity.setCode(result.getString("code"));
					districtEntity.setName(result.getNString("name"));
				}
		}catch(SQLException ex) {
			ex.printStackTrace();
		};
		return districtEntity;
	}

}
