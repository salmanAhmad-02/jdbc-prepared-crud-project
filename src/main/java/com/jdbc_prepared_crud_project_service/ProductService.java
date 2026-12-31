package com.jdbc_prepared_crud_project_service;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.jdbc_prepared_crud_project_dao.InsertProductDao;
import com.jdbc_prepared_crud_project_dao.UpdateProductDao;
import com.jdbc_prepared_crud_project_dto.ProductRequestDto;
import com.jdbc_prepared_crud_project_exceptions.InvalidProductExpiryDateException;
import com.jdbc_prepared_crud_project_exceptions.InvalidProductManfactureDateException;
import com.jdbc_prepared_crud_project_exceptions.InvalidProductNameException;
import com.jdbc_prepared_crud_project_exceptions.InvalidProductPriceException;

/**
 * @see ProductService
 * @see ProductRequestDto
 * @see InsertProductDao
 * @see UpdateProductDao
 * @see ValidateProduct
 * @see InvalidProductNameException
 * @see InvalidProductPriceException
 * @see InvalidProductManfactureDateException
 * @see InvalidProductExpiryDateException
 * 
 * @author SALMAN AHMAD
 */
public class ProductService {
	
	private InsertProductDao insertProductDao = new InsertProductDao();
	
	/**
	 * This method communicates with ProductController and InsertProductDao
	 * 
	 * @param productRequestDto
	 */
	public void saveProduct(ProductRequestDto productRequestDto) {
		try {
			ValidateProduct.validateName(productRequestDto.getName());
			ValidateProduct.validatePrice(productRequestDto.getPrice());
			ValidateProduct.validateMfgDate(productRequestDto.getMfgDate());
			ValidateProduct.validateExpDate(productRequestDto.getMfgDate(), productRequestDto.getExpDate());

			insertProductDao.saveProduct(productRequestDto);

		} catch (InvalidProductNameException | InvalidProductPriceException | InvalidProductManfactureDateException
				| InvalidProductExpiryDateException e) {

			e.printStackTrace();
		}
	}

	/**
	 * This method allow the controller class to update the price of the existing
	 * product in the database by passing the {@code id} and the updated price of
	 * the product as {@code price}.
	 * 
	 * @param id
	 * @param price
	 * @return String Massage to the controller class.
	 */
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

	public int[] insertMultipleProducts(List<ProductRequestDto> dtos) {

		for (ProductRequestDto productRequestDto : dtos) {
			try {
				ValidateProduct.validateName(productRequestDto.getName());
				ValidateProduct.validatePrice(productRequestDto.getPrice());
				ValidateProduct.validateMfgDate(productRequestDto.getMfgDate());
				ValidateProduct.validateExpDate(productRequestDto.getMfgDate(), productRequestDto.getExpDate());
				
			} catch (InvalidProductNameException | InvalidProductPriceException | InvalidProductManfactureDateException
					| InvalidProductExpiryDateException e) {
				
				System.out.println(e.getMessage());
			}
			
		}
		int[] a = insertProductDao.saveMultipleProducts(dtos);
		return a;
	}
}
