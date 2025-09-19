package com.ex.lamda.java8;

import java.util.Optional;

public class OptionalExample {
	
	public static void main(String[] args) {
		
		String result = " abc ";
		
		
		  if (result != null && result.contains("abc")) {
			  System.out.println(result); 
			  }
		 
		  String result1 = "";
		
		 Optional<String> of = Optional.of(result1);
		 Optional<String> ofNullable = Optional.ofNullable(result1);
		 Optional<String> empty = Optional.empty();
		 
		 
			
		 of.filter(res -> res.contains("abc")).map(String::trim).ifPresent(res -> System.out.println(res));
			 
		 
	}
	
	
	
}



