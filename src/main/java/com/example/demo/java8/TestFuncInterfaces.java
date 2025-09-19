package com.example.demo.java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TestFuncInterfaces {

	public static void main(String[] args) {
		
		
		//Predicate
		List<Integer> asList2 = Arrays.asList(10,20,30,40,50,60,70);
		Predicate<Integer> pr = (i) -> i > 20;
		Predicate<Integer> pr1 = (i) -> i < 70;
		List<Integer> collect = asList2.stream().filter(pr.and(pr1)).collect(Collectors.toList());
		collect.forEach(System.out::println);
		
		
		
		List<String> asList = Arrays.asList("Apple","Apricot", "mango", "orange");
		
		Predicate<String> profile = (s) -> s.contains("mango1");
		long count = asList.stream().filter(profile).count();
		
		//Predicate
		Predicate<String> p = (s) -> s.startsWith("A");
		for (String string : asList) {
			
			if(p.test(string)) {
				System.out.println(string);
				
				
			}
			
		}
		
	
		//Function
		Function<String, Integer> f =  s -> {
			return s.length();
		};
		
		System.out.println(f.apply("kumar"));
		
		
		Function<String, Integer> f1 = t -> t.length();
		Function<Integer, Integer> f2 = num -> num * 2;
		
		Integer result = f1.andThen(f2).apply("kumar");
		
		/*
		 * Integer result = f1.apply("kumar"); 
		 * Integer result1 = f2.apply(result);
		 */
		
		System.out.println(result);
		
		
		
		

	}

}
