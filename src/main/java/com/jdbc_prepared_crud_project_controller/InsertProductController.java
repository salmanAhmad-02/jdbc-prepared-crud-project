package com.jdbc_prepared_crud_project_controller;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import com.jdbc_prepared_crud_project_dto.ProductRequestDto;
import com.jdbc_prepared_crud_project_service.ProductService;

public class InsertProductController {

	public final ProductService productService;

	public InsertProductController(ProductService productService) {
		this.productService = productService;
	}

	public void addProduct() {

		ProductRequestDto productRequestDto = new ProductRequestDto();

		Scanner scanner = new Scanner(System.in);
		try (scanner) {

			System.out.println("Enter Product Name : ");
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
	public static void main(String[] args) {
		
		List<ProductRequestDto> products = new ArrayList<>();

		// 1. Valid
		products.add(new ProductRequestDto(
		    "Mouse",
		    1500.00,
		    LocalDate.of(2026, 1, 10),
		    LocalDate.of(2029, 1, 10)
		));

		// 2. Invalid: violates CHECK constraint
		products.add(new ProductRequestDto(
		    "Laptop Pro",
		    65000.00,
		    LocalDate.of(2026, 1, 10),
		    LocalDate.of(2029, 1, 10)
		));

		// 3. Valid
		products.add(new ProductRequestDto(
		    "Keyboard",
		    2500.00,
		    LocalDate.of(2026, 2, 10),
		    LocalDate.of(2029, 2, 10)
		));
		
		ProductService service = new ProductService();
		int[] res = service.insertMultipleProducts(products);
		if(res.length == products.size()) {
			System.out.println("Poduct save successfuly");
		}else {
			System.out.println("Something went wrong !");
		}
	}
}
