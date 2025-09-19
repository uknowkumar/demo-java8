package com.example.demo.java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class TestConsumer {
	
	public static void main(String[] args) {
		
		/*
		 * Consumer<String> tc = (t) -> System.out.println(t);
		 * 
		 * tc.accept("kumar");
		 * 
		 * Consumer<String> con1 = (t) -> System.out.println(t + "world !");
		 * Consumer<String> con2 = (t) -> System.out.println(t + "Java ");
		 * con1.andThen(con2).accept(" Hellow ");
		 */
		

		List<Integer> nums = Arrays.asList(1,2,3,4,5,6,7,8,9);
		
		Consumer<Integer>  con3 = (t) -> System.out.println(t);
		nums.forEach(con3);
	}



}
