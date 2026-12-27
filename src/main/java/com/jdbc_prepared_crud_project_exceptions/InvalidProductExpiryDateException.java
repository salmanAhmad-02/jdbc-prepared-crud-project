package com.jdbc_prepared_crud_project_exceptions;

public class InvalidProductExpiryDateException extends Exception{

	private static final long serialVersionUID = 1L;
	
	public InvalidProductExpiryDateException(String msg) {
		super(msg);
	}

}
