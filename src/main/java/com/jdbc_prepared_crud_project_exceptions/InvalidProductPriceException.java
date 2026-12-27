package com.jdbc_prepared_crud_project_exceptions;

public class InvalidProductPriceException extends Exception {
	
	private static final long serialVersionUID = 1L;

	public InvalidProductPriceException(String msg) {
		super(msg);
	}
}
