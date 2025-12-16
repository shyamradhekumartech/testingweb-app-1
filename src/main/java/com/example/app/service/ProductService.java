package com.example.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.app.dao.ProductRepository;
import com.example.app.model.Product;

@Service
public class ProductService {

	@Autowired
	private ProductRepository productRepository;
	
	public Product getProduct() {
		return productRepository.getProduct();
	}
	
}
