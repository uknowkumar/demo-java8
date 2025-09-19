package com.ex.lamda.java8;

import java.util.Optional;

public class OptionalExample2 {
	
	public static void main(String[] args) {
		
		Optional<Object> empty = Optional.empty();
		System.out.println(empty); 
		
		//String email = "kumar@gmail.com";
		String email = null;
	
		
		/*
		 * Optional<String> of = Optional.of(email); System.out.println(of);
		 */
		 
		
		Optional<String> ofNullable = Optional.ofNullable(email);
		String orElse = ofNullable.orElse("default@gmail.com");
		
		String orElseGet = ofNullable.orElseGet(()-> "default@gmail.com");
		
		System.out.println(orElse); 
		System.out.println(orElseGet); 
		
		String orElseThrow = ofNullable.orElseThrow(()-> new IllegalArgumentException("Email not exist"));
		System.out.println(orElseThrow); 
		/*
		 * if (ofNullable.isPresent()) { System.out.println(ofNullable.get()); }else {
		 * System.out.println("no value in ofNullable"); }
		 */
		
		
		
	}
}


class Employee{
	
	private Integer empId;
	private String empName;
	private String empEmail;
	
	
	public Employee(Integer empId, String empName, String empEmail) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empEmail = empEmail;
	}
	
	
	public Integer getEmpId() {
		return empId;
	}

	public void setEmpId(Integer empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getEmpEmail() {
		return empEmail;
	}

	public void setEmpEmail(String empEmail) {
		this.empEmail = empEmail;
	}

	
	
	
	
	
}

