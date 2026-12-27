package com.jdbc_prepared_crud_project_service;

import com.jdbc_prepared_crud_project_dao.InsertProductDao;
import com.jdbc_prepared_crud_project_dto.ProductRequestDto;
import com.jdbc_prepared_crud_project_exceptions.InvalidProductExpiryDateException;
import com.jdbc_prepared_crud_project_exceptions.InvalidProductManfactureDateException;
import com.jdbc_prepared_crud_project_exceptions.InvalidProductNameException;
import com.jdbc_prepared_crud_project_exceptions.InvalidProductPriceException;

public class ProductService {
	
	public void saveProduct(ProductRequestDto productRequestDto) {
		try {
			ValidateProduct.validateName(productRequestDto.getName());
			ValidateProduct.validatePrice(productRequestDto.getPrice());
			ValidateProduct.validateMfgDate(productRequestDto.getMfgDate());
			ValidateProduct.validateExpDate(productRequestDto.getMfgDate(), productRequestDto.getExpDate());
			
			InsertProductDao.save(productRequestDto);
			
			
		} catch (InvalidProductNameException | InvalidProductPriceException 
				| InvalidProductManfactureDateException | InvalidProductExpiryDateException e) {
			
			e.printStackTrace();
		}
	}
}
