package com.jdbc_prepared_crud_project_controller;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import com.jdbc_prepared_crud_project_dao.DisplayProductDao;
import com.jdbc_prepared_crud_project_dto.ProductResponseDto;
public class DisplayProductController {
	
	public void getProductById() {

		try (Scanner scanner = new Scanner(System.in)) {
			System.out.println("Enter Product id : ");
			int id = scanner.nextInt();
			DisplayProductDao displayProductDao = new DisplayProductDao();
			ProductResponseDto responseDto = displayProductDao.displayById(id);
			if (responseDto != null) {
				System.out.println(responseDto);
			} else {
				System.out.println("Product with id : " + id + " not exist");
			}
		} catch (InputMismatchException e) {
			System.out.println("Please enter a valid numeric product ID.");
		}
	}

	public void getAllProducts() {

		DisplayProductDao displayProductDao = new DisplayProductDao();
		List<ProductResponseDto> productList = displayProductDao.displayAll();

		if (!productList.isEmpty()) {
			productList.forEach(System.out::println);
		} else {
			System.out.println("No Product record exist.");
		}
	}
	public void selectDisplay() {
		
		System.out.println("Press 1 to display any particular product");
		System.out.println("Press 2 to display all products");
		
		try(Scanner scanner = new Scanner(System.in)){
			int ch = scanner.nextInt();
			
			if(ch == 1) {
				getProductById();
			}
			else if (ch == 2) {
				getAllProducts();
			}
			else {
				System.out.println("Enter valid choice ");
				selectDisplay();
			}
		}catch (InputMismatchException e) {
			
			System.err.println(e.getMessage());
			selectDisplay();
			
		}
	}
}
