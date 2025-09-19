package com.core.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;

public class TestTerminalOps {

	public static void main(String[] args) {
		
		//Print all names from a List
		List<String> asList = Arrays.asList("Watermelon", "Orange", "Apple");
		asList.stream().forEach(System.out::println);
		
		//create a list of numbers greater than 40 from given list.
		List<Integer> asList2 = Arrays.asList(30,50,20,10,60,90,40,70,80);
		List<Integer> collect = asList2.stream().filter(num -> num > 40).collect(Collectors.toList());
		System.out.println(collect);
		
		//find the first number greater than 40 from a list.
		Optional<Integer> findFirst = asList2.stream().filter(num -> num > 40).findFirst();
		findFirst.ifPresent(num -> System.out.println("findFirst -> " + num));
		
		
		//find the sum of all numbers from alist.
		
		Integer sum = asList2.stream().reduce(0, Integer::sum);
		System.out.println("sum " + sum); 
		
		Integer sum1 = asList2.stream().reduce(0, (n1,n2) -> Integer.sum(n1, n2));
		System.out.println("sum1 " + sum1);
		
		// count the number of strings with length greater than 6
		List<String> asList1 = Arrays.asList("Watermelon", "Orange", "Apple");
		long count = asList1.stream().filter(str -> str.length() > 5).count();
		System.out.println(count);
		
		//check if all numbers are even in list
		
		boolean allMatch = asList2.stream().allMatch(num -> num % 2 == 0);
		System.out.println("given all numbers are even -> " + allMatch);
		
		//Check any number in a list is greater than 50
		boolean anyMatch = asList2.stream().anyMatch(num -> num > 500);
		System.out.println("any number in a list is greater than 500 -> " + anyMatch);
		
		
		//Check if no string in a list start with Z.
		boolean noneMatch = asList1.stream().noneMatch(str -> str.startsWith("Z"));
		System.out.println("no string in a list start with Z -> " + noneMatch);
		
		
		//Convert list of strings to an Array
		List<String> asList5 = new ArrayList<String>();
		asList5.add("Kumar");
		asList5.add("swami");
		asList5.add("gasikanti");
		String[] array =  asList5.stream().toArray(String[]::new);
		System.out.println("list of strings to an Array -> " + Arrays.toString(array));
		
	}

}
