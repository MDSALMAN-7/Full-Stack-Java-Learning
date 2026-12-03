package com.set.hashsetclass3;

class Employee{
	String name;

	public Employee(String name) {
		super();
		this.name = name;
	}
	
	@Override
	public boolean equals(Object e2) {
		System.out.println("Employee equals().....");
		Employee emp2 = (Employee) e2;
		boolean result = emp2.name.equals(this.name);
		return result;
	}
	
	@Override
	public int hashCode() {
		int hash = this.name.hashCode();
		return hash;
	}
	
	
}

class Salman{
	String name;

	public Salman(String name) {
		super();
		this.name = name;
	}
	
	@Override
	public boolean equals(Object s) {
		System.out.println("Employee equals().....");
		Salman emp2 = (Salman) s;
		boolean result = emp2.name.equals(this.name);
		return result;
	}
}

public class EqualsOverride {
	public static void main(String[] args) {
		Employee e1 = new Employee("Rohit");
		Employee e2 = new Employee("Rohit");
		Salman s = new Salman("Rohit");
		
		System.out.println(e1.equals(s));
		
	}
}
