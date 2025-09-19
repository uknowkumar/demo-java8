package com.ex.lamda.java8;

interface Calc{
	int add(int a, int b);
}

public class LambdaEx2 {

	public static void main(String[] args) {
		
		/*
		 * Calc clac = new Calc() {
		 * 
		 * @Override public int add(int a, int b) { // TODO Auto-generated method stub
		 * return a+b; } };
		 * 
		 * System.out.println(clac.add(10, 20));
		 */
		
		
		Calc c = (a, b) -> {
			return a +b ;
			
		};
		
		System.out.println(c.add(10, 20));
	}

}
