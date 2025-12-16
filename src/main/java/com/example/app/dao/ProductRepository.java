package com.example.app.dao;

import org.springframework.stereotype.Repository;

import com.example.app.model.Product;

@Repository
public class ProductRepository {

	public Product getProduct() {
		Product product = new Product();
		product.setProductName("Laptop");
		product.setProductPrice("₹ 154449");
		product.setProductValid(true);
		return product;
	}
	
}
