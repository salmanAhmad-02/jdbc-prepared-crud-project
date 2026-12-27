package com.jdbc_prepared_crud_project_dao;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.jdbc_prepared_crud_project_connection.BuildConnectionToDataBase;

public class ProductDao {
	
	public static boolean existById(int id){
		
		String existQuery = "SELECT EXISTS (SELECT 1 FROM products WHERE id = ?)";
		
		try(Connection connection = BuildConnectionToDataBase.makeMyDatabaseConnection()){
			
			PreparedStatement ps = connection.prepareStatement(existQuery);
			ps.setInt(1, id);
			
			try(ResultSet rs = ps.executeQuery()){
				
				if (rs.next()) {
	                return rs.getBoolean(1);
	            }
			}
			
		} catch (ClassNotFoundException | SQLException | IOException e) {
			
			e.printStackTrace();
		}
		return false;
	}

}
