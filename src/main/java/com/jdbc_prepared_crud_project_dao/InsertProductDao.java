package com.jdbc_prepared_crud_project_dao;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import com.jdbc_prepared_crud_project_connection.BuildConnectionToDataBase;
import com.jdbc_prepared_crud_project_dto.ProductRequestDto;

/**
 * This is InsertProductDao class is communicate directly with the database and
 * help to perform product insertion.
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

	private static final String INSERTQUERY = "insert into products(name,price,mfgDate,expDate,registrationDateTime) values(?,?,?,?,?)";

	/**
	 * 
	 * @param productRequestDto This method take parameter of ProductRequestDto type
	 *                          object.
	 */
	public void saveProduct(ProductRequestDto productRequestDto) {

		try (Connection connection = BuildConnectionToDataBase.makeMyDatabaseConnection()) {

			try (PreparedStatement ps = connection.prepareStatement(INSERTQUERY)) {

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

	public int[] saveMultipleProducts(List<ProductRequestDto> dtos) {

		try (Connection connection = BuildConnectionToDataBase.makeMyDatabaseConnection();
				PreparedStatement ps = connection.prepareStatement(INSERTQUERY)) {

			for (ProductRequestDto productRequestDto : dtos) {

				ps.setString(1, productRequestDto.getName());
				ps.setDouble(2, productRequestDto.getPrice());
				ps.setObject(3, productRequestDto.getMfgDate());
				ps.setObject(4, productRequestDto.getExpDate());
				ps.setObject(5, LocalDateTime.now());

				ps.addBatch();
			}
			connection.setAutoCommit(false);
			int[] a = ps.executeBatch();

			if (a.length == dtos.size()) {

				connection.commit();
				return a;
			} else {
				connection.rollback();
				return null;
			}
		} catch (ClassNotFoundException | SQLException | IOException e) {

			e.printStackTrace();
		}
		return null;
	}
}
