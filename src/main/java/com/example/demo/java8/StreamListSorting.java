package com.example.demo.java8;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamListSorting {

	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("Mango");
		list.add("Orange");
		list.add("Apple");
		list.add("Banana");
		
		List<String> sortedList = list.stream().sorted(Comparator.naturalOrder()).collect(Collectors.toList());
		sortedList.forEach((s)-> System.out.println(s));
		
		List<String> sortedList1 = list.stream().sorted((o1, o2)-> o1.compareTo(o2)).
				collect(Collectors.toList());
		sortedList1.forEach((s)-> System.out.println(s));
		
		List<String> sortedList3 = list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		sortedList3.forEach((s)-> System.out.println(s));

	}

}
