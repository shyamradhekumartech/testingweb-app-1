package com.example.app.controller;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.app.model.Product;
import com.example.app.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {

	@Autowired
	private ProductService productService;
	
	@Value("${server.port:default_value}")
	private String serverPortNumber;
	
	@Value("${spring.application.name}")
	private String applicationName;
	
	@GetMapping("/")
	ResponseEntity<String> getProduct() {
		return ResponseEntity.ok("Product: Laptop");
	}
	
	@GetMapping("/1")
	ResponseEntity<Product> getProductFromService() {
		return ResponseEntity.ok(productService.getProduct());
	}
	
	@GetMapping("/2")
	ResponseEntity<Object> getSpringApplicationDetails() {
		Map<String, String> map = new LinkedHashMap<>();
		map.put("serverPortNumber", serverPortNumber);
		map.put("applicationName", applicationName);
		
		return ResponseEntity.ok(map);
	}
	
}
