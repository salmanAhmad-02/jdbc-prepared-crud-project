package com.jdbc_prepared_crud_project_dao;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

import com.jdbc_prepared_crud_project_connection.BuildConnectionToDataBase;
import com.jdbc_prepared_crud_project_dto.ProductResponseDto;
/**
 * @author SALMAN AHMAD
 * @see DisplayProductDao
 * @see InsertProductController
 * 
 * This class directly communicate with the data base and provide methods to fetch records.
 */
public class DisplayProductDao {

	/**
	 * This method is used to fetch the record of product with the given id.
	 * 
	 * @param id
	 * @return ProductResposeDto
	 *  
	 */
	public ProductResponseDto displayById(int id) {

		String selectQuery = "SELECT * FROM products where id = ?";

		try (Connection connection = BuildConnectionToDataBase.makeMyDatabaseConnection();
				PreparedStatement ps = connection.prepareStatement(selectQuery)) {

			ps.setInt(1, id);

			ProductResponseDto responseDto = new ProductResponseDto();
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {

					responseDto.setId(rs.getInt("id"));
					responseDto.setName(rs.getString("name"));
					responseDto.setPrice(rs.getDouble("price"));
					LocalDate mfgDate = rs.getDate("mfgDate").toLocalDate();
					responseDto.setMfgDate(mfgDate);
					LocalDate expDate = rs.getDate("expDate").toLocalDate();
					responseDto.setExpDate(expDate);
					LocalDateTime registerDateTime = rs.getTimestamp("registrationDateTime").toLocalDateTime();
					responseDto.setRegistrationDateTime(registerDateTime);

				}
			}

			return responseDto;

		} catch (ClassNotFoundException | SQLException | IOException e) {

			e.printStackTrace();
		}
		return null;
	}
	
	/**
	 *  This method is used to get all the record of the database binded in List collection.
	 * 
	 * @return List<ProductResponseDto>
	 * 
	 */
	public List<ProductResponseDto> displayAll() {
		
		String query = "SELECT * FROM products";
		List<ProductResponseDto> products = new ArrayList<>();
		
		try(Connection connection = BuildConnectionToDataBase.makeMyDatabaseConnection();
				PreparedStatement ps = connection.prepareStatement(query);
				ResultSet rs = ps.executeQuery()){
			
			while(rs.next()) {
				
				ProductResponseDto responseDto = new ProductResponseDto();
				
				responseDto.setId(rs.getInt("id"));
				responseDto.setName(rs.getString("name"));
				responseDto.setPrice(rs.getDouble("price"));
				LocalDate mfgDate = rs.getDate("mfgDate").toLocalDate();
				responseDto.setMfgDate(mfgDate);
				LocalDate expDate = rs.getDate("expDate").toLocalDate();
				responseDto.setExpDate(expDate);
				LocalDateTime registerDateTime = rs.getTimestamp("registrationDateTime").toLocalDateTime();
				responseDto.setRegistrationDateTime(registerDateTime);
				
				products.add(responseDto);
			}
			
		} catch (ClassNotFoundException | SQLException | IOException e) {
			
			e.printStackTrace();
		}

		return products;
	}
}
