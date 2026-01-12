package com.Inventory.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Inventory.Entity.Product;
import com.Inventory.Repository.productReposity;

@Service
public class productService implements IproductService {

	@Autowired
	private productReposity productRepo;// Automatically inject

	public Product addProduct(Product product) {
		return productRepo.save(product);
	}

	public Product UpdateQty(Integer id, Integer qty) {
		Product product = productRepo.findById(id)
				.orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

		product.setProduct_Qty(qty);
		return productRepo.save(product);
	}

	public void deleteProduct(Integer id) {
		if (!productRepo.existsById(id)) {
			throw new RuntimeException("Cannot delete. Product not found with id: " + id);
		}
		productRepo.deleteById(id);
	}

	public List<Product> getAllProduct() {
		return productRepo.findAll();
	}

}
