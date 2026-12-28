package com.jdbc_prepared_crud_project_dao;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.jdbc_prepared_crud_project_connection.BuildConnectionToDataBase;
import com.jdbc_prepared_crud_project_dto.ProductResponseDto;

public class DisplayProductDao {

	public ProductResponseDto findById(int id) {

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
}
