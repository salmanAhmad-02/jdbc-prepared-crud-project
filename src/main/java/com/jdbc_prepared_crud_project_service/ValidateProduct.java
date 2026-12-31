package com.jdbc_prepared_crud_project_service;

import java.time.LocalDate;

import com.jdbc_prepared_crud_project_exceptions.InvalidProductExpiryDateException;
import com.jdbc_prepared_crud_project_exceptions.InvalidProductManfactureDateException;
import com.jdbc_prepared_crud_project_exceptions.InvalidProductNameException;
import com.jdbc_prepared_crud_project_exceptions.InvalidProductPriceException;

public class ValidateProduct {

	public static void validateName(String name) throws InvalidProductNameException {

		if (name == null || name.isBlank() || !name.matches("[A-Za-z0-9 .()_+&-]+")) {
			throw new InvalidProductNameException("Invalid name passed.");
		}
	}

	public static void validatePrice(double price) throws InvalidProductPriceException {

		if (!Double.isFinite(price) || price <= 0) {
			throw new InvalidProductPriceException("Price must be a finite positive value.");
		}
	}

	public static void validateMfgDate(LocalDate mfgDate) throws InvalidProductManfactureDateException {
		
		if(mfgDate == null) {
			throw new InvalidProductManfactureDateException("Manufacturing date is required.");
		}
		if(mfgDate.isAfter(LocalDate.now())){
			throw new InvalidProductManfactureDateException("Manufacture date can't in future.");
		}
	}

	public static void validateExpDate(LocalDate mfgDate, LocalDate expDate)
			throws InvalidProductExpiryDateException {

		if (expDate == null) {
			throw new InvalidProductExpiryDateException("Expiry date is required.");
		}
		if (!expDate.isAfter(mfgDate)) {
			throw new InvalidProductExpiryDateException("Expiry date must be after manufacturing date.");
		}
	}
}
