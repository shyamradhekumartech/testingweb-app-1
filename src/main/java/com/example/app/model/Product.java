package com.example.app.model;

public class Product {
	
	private String productName;
	private String productPrice;
	private boolean isProductValid;
	
	public Product() {
	}

	public String getProductName() {
		return productName;
	}
	
	public void setProductName(String productName) {
		this.productName = productName;
	}
	
	public String getProductPrice() {
		return productPrice;
	}
	
	public void setProductPrice(String productPrice) {
		this.productPrice = productPrice;
	}
	
	public boolean isProductValid() {
		return isProductValid;
	}
	
	public void setProductValid(boolean isProductValid) {
		this.isProductValid = isProductValid;
	}

}
