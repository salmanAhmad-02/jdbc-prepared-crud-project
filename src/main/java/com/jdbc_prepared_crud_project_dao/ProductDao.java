package com.jdbc_prepared_crud_project_dao;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.jdbc_prepared_crud_project_connection.BuildConnectionToDataBase;

public class ProductDao {
	
	public static boolean existById(int id){
		
		try(Connection connection = BuildConnectionToDataBase.makeMyDatabaseConnection()){
			
			String existQuery = "SELECT EXISTS (SELECT 1 FROM registrations WHERE id = ? LIMIT 1)"; 
			
			PreparedStatement ps = connection.prepareStatement(existQuery);
			ps.setInt(1, id);
			
			try(ResultSet rs = ps.executeQuery()){
				return rs.next();
			}
			
		} catch (ClassNotFoundException | SQLException | IOException e) {
			
			e.printStackTrace();
			return false;
		}
		
	}

}
