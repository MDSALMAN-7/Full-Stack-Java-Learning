package com.set.hashsetclass4treeNode;

public class Student {
	String name;
	String branch;
	int rollNo;
	public Student(String name, String branch, int rollNo) {
		super();
		this.name = name;
		this.branch = branch;
		this.rollNo = rollNo;
	}
	
	public int hashCode() {
		return 54321234;
	}
}
