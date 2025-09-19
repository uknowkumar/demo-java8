package com.example.demo.java8;

@FunctionalInterface
 interface TestFunc {
	
	void abstractFunc(int x, int y);
	default void normFunc() {
		System.out.println("Hello");
	
	}
	
	
	
	
 }
	public class TestFunctionalInterface{
		
		public static void main(String args[]) {
			
			System.out.println("Hello1");
			TestFunc fi = ( x,  y) -> {
				System.out.println(x+y);
				System.out.println(x-y);
				System.out.println(x*y);
			};
			System.out.println("Hello2");
			System.out.println("Hello3");
			fi.abstractFunc(100,10);

			
		}
	}

