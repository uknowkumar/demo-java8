package com.core.test;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;


/*class Movie implements Comparator<Movie>{
	
	

	@Override
	public int compare(Movie o1, Movie o2) {
		// TODO Auto-generated method stub
		return 0;
	}
	
}*/

public class TestSort {

	public static void main(String[] args) {
			List<Integer> nums = Arrays.asList(1, 0, -3, 0, 5, -2, 0, 8, 0, -4);
			List<Integer> concat = Stream.concat(nums.stream().filter(n-> n != 0), 
					nums.stream().filter(n-> n==0)).collect(Collectors.toList());
			System.out.println(concat);
		
		

	}

}
