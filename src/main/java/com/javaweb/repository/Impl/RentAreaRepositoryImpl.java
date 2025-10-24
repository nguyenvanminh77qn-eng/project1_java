package com.javaweb.repository.Impl;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.javaweb.repository.RentAreaRepository;
import com.javaweb.repository.entity.RentAreaEntity;
import com.javaweb.utils.ConnectionJDBCUtil;
@Repository
public class RentAreaRepositoryImpl implements RentAreaRepository {

	@Override
	public List<RentAreaEntity> findByBuildingId(String id) {
		List<RentAreaEntity> list = new ArrayList<>();
		String sql = "SELECT * FROM  rentarea WHERE building_id = '"+ id+"'; ";
		try(Connection conn = ConnectionJDBCUtil.getConnection();
			Statement st = conn.createStatement();
			ResultSet result = st.executeQuery(sql);){
			while(result.next()) {
				RentAreaEntity rentArea = new RentAreaEntity();
				rentArea.setId(result.getString("id"));
				rentArea.setValue(result.getDouble("value"));
				rentArea.setBuildingId(result.getString("building_id"));
				list.add(rentArea);
			}
		}catch(SQLException ex) {
			ex.printStackTrace();
		}
		return list;
	}

}
