package com.jdbc_prepared_crud_project_controller;

import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;

import com.jdbc_prepared_crud_project_dao.UpdateProductDao;
import com.jdbc_prepared_crud_project_service.ProductService;

public class UpdateProductController {

	private ProductService productService = new ProductService();

	public void updateProductExpDateById() {

		UpdateProductDao updateProductDao = new UpdateProductDao();

		boolean res = updateProductDao.updateProductExpDateById(2, LocalDate.parse("2028-10-10"));

		String msgString = res ? "Data updated " : "Check your id , or something went wrong";

		System.out.println(msgString);
	}

	public void updateProductPriceById() {

		try (Scanner scanner = new Scanner(System.in)) {
			System.out.println("Enter Product id : ");
			int id = scanner.nextInt();

			System.out.println("Enter New Price : ");
			double price = scanner.nextDouble();

			String msg = productService.updateProductPriceById(id, price);

			System.out.println(msg);

		} catch (InputMismatchException e) {
			e.printStackTrace();
		}
	}

	public void selectUpdate() {

		System.out.println("Press 1 to update price of product.");
		System.out.println("Press 2 to update expire date of product.");

		try (Scanner scanner = new Scanner(System.in)) {
			int ch = scanner.nextInt();

			if (ch == 1) {
				updateProductPriceById();
				;
			} else if (ch == 2) {
				updateProductExpDateById();
			} else {
				System.out.println("Enter valid choice ");
				selectUpdate();
			}
		} catch (InputMismatchException e) {

			System.err.println(e.getMessage());
			selectUpdate();
		}
	}
}
