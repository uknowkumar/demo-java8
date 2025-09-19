package com.example.demo.java8;

import java.util.function.Predicate;

public class TestPredicate  {

	public static void main(String[] args) {
		Predicate<Integer> tp = (Integer t) -> {
			if ( t % 2 == 0) {
				return true;
			}
			else {
				return false;
			}
		};
	
			System.out.println(tp.test(10)); 
			
			   Predicate<Integer> lesserthan = (Integer i) -> (i < 18);
				     System.out.println(lesserthan.test(10)); 
			   
			   
		         

	}
	
	
}
