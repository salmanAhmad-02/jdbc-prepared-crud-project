package com.jdbc_prepared_crud_project_dao;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.jdbc_prepared_crud_project_connection.BuildConnectionToDataBase;
/**
 * This Class is directly communicate with database.
 * 
 * @author SALMAN AHMAD
 * @see ProductService
 * @see InsertProductController
 * 
 * 
 */

public class DeleteProductDao {
	/**
	 * 
	 * @param id
	 * @return boolean
	 * 
	 * This method is used to delete the product from database using the product id.
	 */
	public boolean deleteById(int id) {
		String deleteQuery = "DELETE FROM products WHERE id = ? ";
		
		try(Connection connection = BuildConnectionToDataBase.makeMyDatabaseConnection();
				PreparedStatement ps = connection.prepareStatement(deleteQuery)){
			ps.setInt(1, id);
			int rowAffected = ps.executeUpdate();
			
			return rowAffected > 0; 
			
		} catch (ClassNotFoundException | SQLException | IOException e) {
			
			e.printStackTrace();
		}
		return false;
		
	}
	
}
