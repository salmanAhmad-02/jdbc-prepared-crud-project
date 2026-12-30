package com.jdbc_prepared_crud_project_controller;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.jdbc_prepared_crud_project_dao.DeleteProductDao;

public class DeleteProductController {
	
	public void deleteProductById() {

		try (Scanner scanner = new Scanner(System.in)) {

			System.out.println("Enter Product id : ");
			int id = scanner.nextInt();
			boolean res = new DeleteProductDao().deleteById(id);
			if (res) {
				System.out.println("Product deleted Sucessfully");
			} else {
				System.out.println("Something went wrong or product with id : " + id + " does not exist. ");
			}

		} catch (InputMismatchException e) {
			System.out.println("Please enter a valid numeric product ID.");
		}
	}

}
