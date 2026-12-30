package com.jdbc_prepared_crud_project_main;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.jdbc_prepared_crud_project_controller.DeleteProductController;
import com.jdbc_prepared_crud_project_controller.DisplayProductController;
import com.jdbc_prepared_crud_project_controller.InsertProductController;
import com.jdbc_prepared_crud_project_controller.UpdateProductController;
import com.jdbc_prepared_crud_project_service.ProductService;

public class MainCnsoleController {

	private ProductService productService = new ProductService();

	public void inputChoices() {
		
		System.out.println("Choice Menu ");
		System.out.println("1. Add Product.");
		System.out.println("2. Display Product");
		System.out.println("3. Update Product");
		System.out.println("4. Delete Product");

		try (Scanner scanner = new Scanner(System.in)) {
			System.out.println("Enter Your Choice :");
			int choice = scanner.nextInt();

			switch (choice) {
			case 1:
				InsertProductController insertContrller = new InsertProductController(productService);
				insertContrller.addProduct();
				break;
			case 2:
				DisplayProductController displayController = new DisplayProductController();
				displayController.selectDisplay();
				break;
			case 3:
				UpdateProductController updateProductController = new UpdateProductController();
				updateProductController.selectUpdate();
				break;
			case 4:
				DeleteProductController deleteProductController = new DeleteProductController();
				deleteProductController.deleteProductById();
				break;
			default:
				System.err.println("Please choose valid Actions.");
				inputChoices();
			}

		} catch (InputMismatchException e) {
			System.out.println("Please Enter valid choice as number.");
			inputChoices();
		}
	}
	public static void main(String[] args) {
		
		System.out.println("Application Starts.....");
		
		System.out.println("Do you want to perform any product operations.\tY:N");
		
		try(Scanner scanner = new Scanner(System.in)) {
			
			char c = scanner.nextLine().charAt(0);
			
			if (c == 'y' || c == 'Y') {
				
				MainCnsoleController mainController = new MainCnsoleController();
				mainController.inputChoices();
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("Exitting .....");
	}
}
