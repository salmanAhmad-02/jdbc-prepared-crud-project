package com.jdbc_prepared_crud_project_main;

import com.jdbc_prepared_crud_project_service.ProductService;
import com.jdbc_prepared_crud_project_controller.ProductController;

public class App {

	public static void main(String[] args) {

		ProductService productService = new ProductService();
		ProductController controller = new ProductController(productService);

//		controller.addProduct();
//		controller.getProductById();
//		controller.getAllProducts();
//		controller.deleteProductById();

//		controller.updateProductExpDateById();
		controller.updateProductPriceById();
	}
}
