package com.jdbc_prepared_crud_project_controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import com.jdbc_prepared_crud_project_dto.ProductRequestDto;
import com.jdbc_prepared_crud_project_service.ProductService;

public class ProductController {
	
	public final ProductService productService;
	
	public ProductController(ProductService productService) {
		this.productService = productService;
	}



	public void addProduct(){
		
		ProductRequestDto productRequestDto = new ProductRequestDto();
		
		Scanner scanner = new Scanner(System.in);
		try(scanner){
			
			System.out.println("Enter Name : ");
			productRequestDto.setName(scanner.nextLine());
			
			System.out.println("Enter Price : ");
			productRequestDto.setPrice(scanner.nextDouble());
			scanner.nextLine();
			
			System.out.println("Enter Manufacturing Date (dd-MM-yyyy): ");

			String mfgDate = scanner.nextLine();

			productRequestDto.setMfgDate(
			    LocalDate.parse(mfgDate, DateTimeFormatter.ofPattern("dd-MM-yyyy"))
			);
			
			System.out.println("Enter Expiry Date (dd-MM-yyyy): ");

			String expDate = scanner.nextLine();

			productRequestDto.setExpDate(
			    LocalDate.parse(expDate, DateTimeFormatter.ofPattern("dd-MM-yyyy"))
			);
			
			
			productService.saveProduct(productRequestDto);
		}
		catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
