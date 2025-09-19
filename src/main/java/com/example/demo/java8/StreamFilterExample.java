package com.example.demo.java8;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamFilterExample {

	public static void main(String[] args) {
		
		List<Product> list = new ArrayList<Product>();
		
		for(Product product : getProducts()) {
			if (product.getPrice() > 35000) {
				list.add(product);
			}
		}
		
		for(Product product : list) {
			System.out.println(product);
		}
		
		 getProducts().stream().filter((product) -> product.getPrice() > 35000).
				forEach(System.out::println);

	}
	
	
	private static List<Product> getProducts(){
		
		List<Product> products = new ArrayList<Product>();
		products.add(new Product(1,"HP", 35000));
		products.add(new Product(2,"Dell", 32000));
		products.add(new Product(1,"Sony", 40000));
		products.add(new Product(1,"Apple", 50000));
		return products;
		
	}
	
}
	
	
	class Product{
		
		private int id;
		private String name;
		private float price;
		
		
		public int getId() {
			return id;
		}

		public void setId(int id) {
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public float getPrice() {
			return price;
		}

		public void setPrice(float price) {
			this.price = price;
		}

	
		
		public Product(int id, String name, float price) {
			super();
			this.id = id;
			this.name = name;
			this.price = price;
		}
		
		@Override
		public String toString() {
			return "Product [id=" + id + ", name=" + name + ", price=" + price + "]";
		}
	
	}


