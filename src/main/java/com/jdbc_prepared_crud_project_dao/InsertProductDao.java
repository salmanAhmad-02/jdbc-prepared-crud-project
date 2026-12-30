package com.jdbc_prepared_crud_project_dao;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;

import com.jdbc_prepared_crud_project_connection.BuildConnectionToDataBase;
import com.jdbc_prepared_crud_project_dto.ProductRequestDto;

/**
 * This is InsertProductDao class is communicate directly with the database and help to perform product insertion.
 * 
 * @see InsertProductDao
 * @see BuildConnectionToDataBase
 * @see ProductService
 * @see ValidateProduct
 * @see InsertProductController
 * 
 * @author SALMAN AHMAD
 */
public class InsertProductDao {
	
	/**
	 * 
	 * @param productRequestDto
	 * This method take parameter of ProductRequestDto type object. 
	 */
	public static void save(ProductRequestDto productRequestDto) {

		try (Connection connection = BuildConnectionToDataBase.makeMyDatabaseConnection()) {

			String insertQueryString = "insert into products(name,price,mfgDate,expDate,registrationDateTime) values(?,?,?,?,?)";

			try (PreparedStatement ps = connection.prepareStatement(insertQueryString)) {

				ps.setString(1, productRequestDto.getName());
				ps.setDouble(2, productRequestDto.getPrice());
				ps.setDate(3, java.sql.Date.valueOf(productRequestDto.getMfgDate()));
				ps.setDate(4, java.sql.Date.valueOf(productRequestDto.getExpDate()));
				ps.setTimestamp(5, java.sql.Timestamp.valueOf(LocalDateTime.now()));

				int a = ps.executeUpdate();

				String msg = a == 1 ? "Data registered successfully " : "Something went wrong !";
				System.out.println(msg);

			}

		} catch (ClassNotFoundException | SQLException | IOException e) {

			e.printStackTrace();
		}
	}
}
