package com.ex.lamda.java8;

interface PrintMessage{
	void display();
}

public class LambdaEx1 {

	public static void main(String[] args) {
		/*
		 * PrintMessage message = new PrintMessage() {
		 * 
		 * @Override public void display() { System.out.println("Hi !");
		 * 
		 * } };
		 */
		
		
		PrintMessage message = () -> {
			 System.out.println("Hi !");
		
		};
		
		message.display();
	}

}
