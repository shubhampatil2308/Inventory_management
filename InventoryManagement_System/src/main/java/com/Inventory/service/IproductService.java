package com.Inventory.service;

import java.util.List;

import com.Inventory.Entity.Product;
 

public interface IproductService {

	Product addProduct(Product product);

	Product UpdateQty(Integer id, Integer qty);

	void deleteProduct(Integer id);

	List<Product> getAllProduct();
	 
	
	 
}
