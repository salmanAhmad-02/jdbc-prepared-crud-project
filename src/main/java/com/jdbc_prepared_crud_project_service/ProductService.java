package com.jdbc_prepared_crud_project_service;

import java.io.IOException;
import java.sql.SQLException;

import com.jdbc_prepared_crud_project_dao.InsertProductDao;
import com.jdbc_prepared_crud_project_dao.UpdateProductDao;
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

		} catch (InvalidProductNameException | InvalidProductPriceException | InvalidProductManfactureDateException
				| InvalidProductExpiryDateException e) {

			e.printStackTrace();
		}
	}

	public String updateProductPriceById(int id, double price) {

		UpdateProductDao updateProductDao = new UpdateProductDao();

		try {
			ValidateProduct.validatePrice(price);
			boolean op = updateProductDao.updateProductPriceById(id, price);
			String msgString = op ? "Price updated successfully" : "Product with ID " + id + " does not exist";
			return msgString;

		} catch (InvalidProductPriceException | ClassNotFoundException | SQLException | IOException e) {
			e.printStackTrace();
			return e.getMessage();

		}
	}
}
