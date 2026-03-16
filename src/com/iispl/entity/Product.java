package com.iispl.entity;

public class Product implements Comparable<Product> {
	private String productName;

	public Product(String productName) {
		this.productName = productName;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}
	
	@Override
	public int compareTo(Product other) {
		// TODO Auto-generated method stub
		return this.getProductName().compareTo(other.getProductName());
	}

	@Override
	public String toString() {
		return "Product [productName=" + productName + "]";
	}
	
	
}
