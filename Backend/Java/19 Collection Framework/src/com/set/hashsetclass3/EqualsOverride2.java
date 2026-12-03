package com.set.hashsetclass3;

import java.util.HashSet;

public class EqualsOverride2 {
	public static void main(String[] args) {
		Employee1 e1 = new Employee1("Salman");
		Employee1 e2 = new Employee1("Salman");
		
		System.out.println(e1.equals(e2));
		
		System.out.println(e1.hashCode() + " "+e2.hashCode());
		
		HashSet<Employee1> set = new HashSet<Employee1>();
		
		set.add(e1);
		set.add(e2);
		
		System.out.println(set.size());
	}
}

class Employee1{
	String name;

	public Employee1(String name) {
		super();
		this.name = name;
	}
	
	
	
	@Override
	public boolean equals(Object e2) {
		Employee1 emp = (Employee1)e2; // DownCasting happen
		boolean result = emp.name.equals(this.name);
		return result;	
	}
	
	@Override
	public int hashCode() {
		int hash = this.name.hashCode();
		return hash;
	}
	
}