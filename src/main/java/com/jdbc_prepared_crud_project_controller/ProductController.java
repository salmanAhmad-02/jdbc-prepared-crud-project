package com.jdbc_prepared_crud_project_controller;

import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;
import java.util.Scanner;

import com.jdbc_prepared_crud_project_dao.DeleteProductDao;
import com.jdbc_prepared_crud_project_dao.DisplayProductDao;
import com.jdbc_prepared_crud_project_dao.UpdateProductDao;
import com.jdbc_prepared_crud_project_dto.ProductRequestDto;
import com.jdbc_prepared_crud_project_dto.ProductResponseDto;
import com.jdbc_prepared_crud_project_service.ProductService;

public class ProductController {

	public final ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	public void addProduct() {

		ProductRequestDto productRequestDto = new ProductRequestDto();

		Scanner scanner = new Scanner(System.in);
		try (scanner) {

			System.out.println("Enter Name : ");
			productRequestDto.setName(scanner.nextLine());

			System.out.println("Enter Price : ");
			productRequestDto.setPrice(scanner.nextDouble());
			scanner.nextLine();

			System.out.println("Enter Manufacturing Date (dd-MM-yyyy): ");

			String mfgDate = scanner.nextLine();

			productRequestDto.setMfgDate(LocalDate.parse(mfgDate, DateTimeFormatter.ofPattern("dd-MM-yyyy")));

			System.out.println("Enter Expiry Date (dd-MM-yyyy): ");

			String expDate = scanner.nextLine();

			productRequestDto.setExpDate(LocalDate.parse(expDate, DateTimeFormatter.ofPattern("dd-MM-yyyy")));

			productService.saveProduct(productRequestDto);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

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
}
