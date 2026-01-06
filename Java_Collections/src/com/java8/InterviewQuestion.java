package com.java8;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class InterviewQuestion {
	public static void main(String[] args) {

		List<Employee> employeeList = Arrays.asList(new Employee("John", BigDecimal.valueOf(23003.89), 26),
				new Employee("Jayanth", BigDecimal.valueOf(23003.89), 26),
				new Employee("Pruthvi", BigDecimal.valueOf(50345.00), 25),
				new Employee("Praveen", BigDecimal.valueOf(30000.00), 25),
				new Employee("Shruti", BigDecimal.valueOf(110000.89), 26),
				new Employee("John", BigDecimal.valueOf(34466.89), 28),
				new Employee("Bhavani", BigDecimal.valueOf(72900.89), 26),
				new Employee("Shivanna", BigDecimal.valueOf(23123.59), 28),
				new Employee("Kumari", BigDecimal.valueOf(17890.89), 25));

		// 1. List employees Based on salary
		System.out.println("1.Sort Based on Salary :::");
		employeeList.stream()
				.sorted((a, b) -> b.getSalary().compareTo(a.getSalary())).collect(Collectors.toList()).forEach(System.out::println);

		System.out.println("2.Find Sum of All salary > 15000 ::"+employeeList.stream().filter(fS-> fS.getSalary().compareTo(BigDecimal.valueOf(15000)) > 0).map(Employee::getSalary).reduce(BigDecimal.ZERO, BigDecimal::add));
	
	
		System.out.println("3.Get Average Salary :::"+employeeList.stream().map(Employee::getSalary).reduce(BigDecimal.ZERO, BigDecimal::add).divide(BigDecimal.valueOf(employeeList.stream().count()),RoundingMode.HALF_DOWN));
	
		System.out.println("4.Third Highesh Salary :::");
		employeeList.stream().sorted((a, b) -> b.getSalary().compareTo(a.getSalary())).skip(2).limit(1).map(Employee::getSalary).forEach(System.out::println);
	
		var groupEmployees = employeeList.stream().collect(Collectors.groupingBy(Employee::getAge,TreeMap::new,Collectors.toSet()));
		System.out.println("5.Group By Age ::"+groupEmployees);
		
		
	}
}

class Employee {
	private String name;

	private BigDecimal salary;

	private int age;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public BigDecimal getSalary() {
		return salary;
	}

	public void setSalary(BigDecimal salary) {
		this.salary = salary;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public Employee(String name, BigDecimal salary, int age) {
		super();
		this.name = name;
		this.salary = salary;
		this.age = age;
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", salary=" + salary + ", age=" + age + "]";
	}
	
}
