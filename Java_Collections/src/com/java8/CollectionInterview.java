package com.java8;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;

public class CollectionInterview {

	public static void main(String[] args) {
		var StudentList = Arrays.asList(new Student(1, "Pruthvi", 12345, 99, "Karnataka", "CSE"),
				new Student(2, "Pruthvi", 32145, 89, "Andhar Pradesh", "MECH"),
				new Student(4, "Jayanth", 98765, 100, "Bihar", "CSE"),
				new Student(3, "David", 23456, 11, "Maharastra", "CIV"),
				new Student(5, "Praveen", 19876, 56, "Maharastra", "INS"),
				new Student(6, "Nithin", 87654, 82, "Karnataka", "EEE"),
				new Student(7, "Pavan", 432178, 62, "Andhar Pradesh", "MECH"),
				new Student(8, "Sachin", 345678, 5, "Andhar Pradesh", "CSE"));

		System.out.println("Find all Students rank Between 50 - 100 :");
		StudentList.stream().filter(rF -> rF.getRank() > 50 && rF.getRank() < 100)
				.sorted((a, b) -> a.getRank().compareTo(b.getRank())).collect(Collectors.toList())
				.forEach(e -> System.out.println(e.toString()));
		
		System.out.println();
		
		System.out.println("Find all Studens who stays in Karnataka , then sort by name ::");
		StudentList.stream().filter(sF-> sF.getState().equals("Karnataka")).sorted(Comparator.comparing(Student::getName,Comparator.reverseOrder())).forEach(sD -> System.out.println(sD.toString()));

		System.out.println();
		System.out.println("Group all Students By Departments :"+StudentList.stream().collect(Collectors.groupingBy(Student::getDepartmentName,Collectors.counting())));
	}

}

class Student {

	private Integer id;

	private String name;

	private Integer phoneNo;

	private Integer rank;

	private String state;

	private String departmentName;

	public Student(Integer id, String name, Integer phoneNo, Integer rank, String state, String departmentName) {
		super();
		this.id = id;
		this.name = name;
		this.phoneNo = phoneNo;
		this.rank = rank;
		this.state = state;
		this.departmentName = departmentName;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", phoneNo=" + phoneNo + ", rank=" + rank + ", state=" + state
				+ ", departmentName=" + departmentName + "]";
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(Integer phoneNo) {
		this.phoneNo = phoneNo;
	}

	public Integer getRank() {
		return rank;
	}

	public void setRank(Integer rank) {
		this.rank = rank;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

}