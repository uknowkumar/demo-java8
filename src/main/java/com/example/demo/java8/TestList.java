package com.example.demo.java8;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

public class TestList {

	public static void main(String args[]) {

		//testCharInString();

		List<ListItems> list = new ArrayList<ListItems>();
		list.add(new ListItems(1, "one"));
		list.add(new ListItems(2, "two"));
		list.add(new ListItems(3, "three"));
		
		Map<Integer,String> map =  new HashMap<Integer,String>();
		
		list.forEach( n -> {
			map.put(n.getKey(), n.getValue());
		});
				
		 
		
		System.out.println("elements in map" + map);
		testCharInString();

	}

	private static void testCharInString() {
		List<Integer> list = new ArrayList<Integer>();
		list.add(10);
		list.add(15);
		list.add(20);
		list.add(25);
		list.add(30);

		System.out.println("elements in list");

		/*
		 * list.forEach( n->{ System.out.println(n); } );
		 * 
		 * System.out.println("even elements in list"); list.forEach(n->{ if(n % 2 == 0)
		 * { System.out.println(n); } }
		 * 
		 * );
		 */

		String s = "kumaraswami";

		boolean allMatch = s.chars().allMatch(Character::isLetter);
		System.out.println("allMatch "+ allMatch);
	}

}

class ListItems {

	private Integer key;
	private String value;

	public ListItems(Integer key, String value) {
		super();
		this.key = key;
		this.value = value;
	}

	public Integer getKey() {
		return key;
	}

	public void setKey(Integer key) {
		this.key = key;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

}
