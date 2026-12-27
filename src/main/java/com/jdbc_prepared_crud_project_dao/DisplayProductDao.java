package com.jdbc_prepared_crud_project_dao;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.jdbc_prepared_crud_project_connection.BuildConnectionToDataBase;
import com.jdbc_prepared_crud_project_dto.ProductRequestDto;

public class DisplayProductDao {
	
	public ProductRequestDto findById(int id) {
		
		if(ProductDao.existById(id)) {
			
			String selectQuery = "SELECT * FROM products where id = ?";
			
			try(Connection connection = BuildConnectionToDataBase.makeMyDatabaseConnection()){
				
				PreparedStatement ps = connection.prepareStatement(selectQuery);
				
				ps.setInt(1, id);
				
				try(ResultSet rs = ps.executeQuery()){
					ProductRequestDto productRequestDto = new ProductRequestDto();
					if (rs.next()) {
						
						productRequestDto.setId(rs.getInt("id"));
						productRequestDto.setName(rs.getString("name"));
						LocalDate mfgDate = rs.getDate("mfgDate").toLocalDate();
						productRequestDto.setMfgDate(mfgDate);
						LocalDate expDate = rs.getDate("expDate").toLocalDate();
						productRequestDto.setExpDate(expDate);
						LocalDateTime registerDateTime = rs.getTimestamp("registrationDateTime").toLocalDateTime();
						productRequestDto.setRegistrationDateTime(registerDateTime);
						
				    }
					return productRequestDto;
				}
				
			} catch (ClassNotFoundException | SQLException | IOException e) {

				e.printStackTrace();
			}
		}
		
		return null;
	}
}
