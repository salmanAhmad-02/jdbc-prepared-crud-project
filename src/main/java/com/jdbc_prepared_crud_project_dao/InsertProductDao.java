package com.jdbc_prepared_crud_project_dao;

import java.sql.Connection;

import com.jdbc_prepared_crud_project_dto.ProductRequestDto;

public class InsertProductDao {
	
	Connection connection = null;
	
	public void saveProduct(ProductRequestDto productRequestDto){
		
		int id = productRequestDto.getId();
		System.out.println(id);
	}
}
