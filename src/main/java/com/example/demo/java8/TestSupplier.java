package com.example.demo.java8;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class TestSupplier {

	public static void main(String[] args) {
		
		Supplier<LocalDateTime> supp = () -> LocalDateTime.now();
		System.out.println(supp.get());
		
	}



}
