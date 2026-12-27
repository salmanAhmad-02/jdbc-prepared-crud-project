package com.jdbc_prepared_crud_project_exceptions;

public class InvalidProductNameException extends Exception{
	
	private static final long serialVersionUID = 1L;

	public InvalidProductNameException(String message) {
		super(message);
	}

}
