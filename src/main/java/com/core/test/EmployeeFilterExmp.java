package com.core.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Employee {

	String name;
	int age;

	@Override
	public String toString() {
		return "Employee [name=" + this.name + ", age=" + this.age + "]";
	}

	public Employee(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

}

public class EmployeeFilterExmp {

	public static void main(String[] args) {
		List<Employee> empList = new ArrayList<Employee>();
		empList.add(new Employee("kumar", 42));
		empList.add(new Employee("swathi", 35));
		empList.add(new Employee("Ashu", 12));
		empList.add(new Employee("Adi", 8));

		List<Employee> filteredEmps = empList.stream().filter(emp -> emp.getAge() < 30).collect(Collectors.toList());
		System.out.println(filteredEmps);

		// map
		List<Integer> numList = Arrays.asList(10, 11, 12, 13, 14, 15);
		System.out.println("before applying map " + numList);

		List<Integer> collect = numList.stream().map(num -> num * 2).collect(Collectors.toList());
		System.out.println("after applying map" + collect);
		
		List<String> namesList = empList.stream().map(emp -> emp.getName()).collect(Collectors.toList());
		System.out.println(namesList);

	}

}
