package com.jdbc_prepared_crud_project_exceptions;

public class InvalidProductManfactureDateException extends Exception {
	
	private static final long serialVersionUID = 1L;
	
	public InvalidProductManfactureDateException(String msg) {
		super(msg);
	}

}
