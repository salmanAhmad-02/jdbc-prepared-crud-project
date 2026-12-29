package com.jdbc_prepared_crud_project_dao;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

import com.jdbc_prepared_crud_project_connection.BuildConnectionToDataBase;



/**
 * @author SALMAN AHMAD
 * 
 * @see UpdateProductDao
 * @see ProductController
 * 
 */
public class UpdateProductDao {
	/**
	 * 
	 * @param id
	 * @param expd
	 * @return boolean
	 * 
	 * This method is responsible to update the product expire date if valid id is passed.
	 */
	public boolean updateProductExpDateById(int id, LocalDate expd) {
		
		String updateExpdQuery = "update products set expDate = ? where id = ?";
		
		try(Connection connection = BuildConnectionToDataBase.makeMyDatabaseConnection();
				PreparedStatement ps = connection.prepareStatement(updateExpdQuery)){
			
			ps.setObject(1, expd);
			ps.setInt(2, id);
			
			int a = ps.executeUpdate();
			
			return a > 0;
			
		} catch (ClassNotFoundException | SQLException | IOException e) {
			
			e.printStackTrace();
		}
		
		return false;
	}
}
