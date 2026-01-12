package com.Inventory.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.Inventory.Entity.Product;
import com.Inventory.service.productService;   
 
@Component
public class Runner implements CommandLineRunner {

	@Autowired
	private productService prodService;

	 

	@Override
	public void run(String... args) { 

		try {
			System.out.println("----------- Add Product ----------");
			Product product = new Product("Cap", 400, 5);
			Product savedProduct = prodService.addProduct(product);
			System.out.println(savedProduct);
 
			System.out.println("----------- All Products ----------");
			prodService.getAllProduct().forEach(System.out::println); // Inhance forLoop
 
			System.out.println("----------- Update Product Qty ----------");
			Integer productId = savedProduct.getProduct_Id();
			Product updatedProduct = prodService.UpdateQty(302, 20);// product id + qty
			System.out.println(updatedProduct);
// 
//			System.out.println("-----------Deleted product ----------");
//			prodService.deleteProduct(902);
//			System.out.println("Deleted product with ID :" + productId);
 
			System.out.println("----------Product After Modification -----------");
			prodService.getAllProduct().forEach(System.out::println);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
