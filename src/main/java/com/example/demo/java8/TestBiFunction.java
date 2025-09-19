package com.example.demo.java8;

import java.util.function.BiFunction;

public class TestBiFunction  {

	//https://www.youtube.com/watch?v=mSwM_3vRqMk
	
	public static void main(String[] args) {
		
		BiFunction<Integer, Integer, Integer> f = ( t,  u) -> {
			
			return t + u;
		
		};
		
		System.out.println(f.apply(10, 20)); 
	}

}
