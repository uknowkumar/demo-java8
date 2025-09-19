package com.core.test;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FlattenFruits {

	public static void main(String[] args) {
	//	flatMap();

		sortNumbersinAscOrder();
	}

	private static void flatMap() {
		List<List<String>> fruits = Arrays.asList(Arrays.asList("Apple", "Mango", "Guava"),
				Arrays.asList("Grapes", "Banana", "Almonds"));

		System.out.println(fruits);

		List<String> allFruits = fruits.stream().flatMap(List::stream).collect(Collectors.toList());
		System.out.println(allFruits);

		List<String> filterFruits = fruits.stream().flatMap(List::stream).filter(str -> str.startsWith("A"))
				.collect(Collectors.toList());
		System.out.println(filterFruits);
	}

	private static void sortNumbersinAscOrder() {

		List<Integer> numList = Arrays.asList(10, 8, 6, 12, 15, 5);
		List<Integer> sorted = numList.stream().sorted((n1, n2) -> n2.compareTo(n1)).toList();
		System.out.println(sorted);

		List<String> namesList = Arrays.asList("gasika", "kumar", "swami");
		List<String> list = namesList.stream().sorted((s1, s2) -> s2.compareTo(s1)).collect(Collectors.toList());
		System.out.println(list);

	}

}
