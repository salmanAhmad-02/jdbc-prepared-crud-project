package com.jdbc_prepared_crud_project_service;


import com.jdbc_prepared_crud_project_dto.ProductRequestDto;
import com.jdbc_prepared_crud_project_exceptions.InvalidProductNameException;
import com.jdbc_prepared_crud_project_exceptions.InvalidProductPriceException;

public class ProductService {
	
	public void saveProduct(ProductRequestDto productRequestDto) throws InvalidProductNameException, InvalidProductPriceException{
		
		validateName(productRequestDto.getName());
		validatePrice(productRequestDto.getPrice());
	}

	private boolean validatePrice(double price) throws InvalidProductPriceException {
	
		if (!Double.isFinite(price) || price <= 0) {
		    throw new InvalidProductPriceException("Price must be a finite positive value.");
		}
		return true;
	}

	private boolean validateName(String name) throws InvalidProductNameException {
		
		if (name == null || name.isBlank() || !!name.matches("[A-Za-z0-9 .()_+&-]+")) {
		   throw new InvalidProductNameException("Ivalid name passed.");
		}
		return true;	
	}

}
