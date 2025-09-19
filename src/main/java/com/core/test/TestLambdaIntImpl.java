package com.core.test;

public class TestLambdaIntImpl {

	public static void main(String[] args) {
		
		TestLambdaInt testSum = (n1,n2) ->  System.out.println(n1 + n2);
		testSum.sum(10, 20);

	}

}
