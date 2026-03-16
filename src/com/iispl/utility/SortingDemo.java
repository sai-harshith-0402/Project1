package com.iispl.utility;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.iispl.entity.Product;

public class SortingDemo {

	public static void main(String[] args) {
//		 TODO Auto-generated method stub
//		List<String> nameList = new ArrayList<>();
//		nameList.add("Harshith");
//		nameList.add("nandu");
//		nameList.add("vishnu");
//		nameList.add("balaji");
//		Collections.sort(nameList);
//		System.out.println("Sorted List : "+nameList);
//		
		List<Product> productList = new ArrayList<>();
		productList.add(new Product("Laptop"));
		productList.add(new Product("SmartPhone"));
		productList.add(new Product("Tablet"));
		productList.add(new Product("Headphones"));
		
		Collections.sort(productList);
		System.out.println("Sorted List : "+productList);
		
	}

}
