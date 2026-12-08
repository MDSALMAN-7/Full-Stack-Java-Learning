package com.set.treesetPR;

import java.util.TreeSet;

class Employee implements Comparable<Employee>{
	int id;
	String name;
	int salary;
	public Employee(int id, String name, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	@Override
	public int compareTo(Employee e) {
		// TODO Auto-generated method stub
		return Integer.compare(e.salary, this.salary);
	}
	
}

public class SortEmployeeBySalary {
	public static void main(String[] args) {
		Employee emp1 = new Employee(101, "Kamdev kumar Rana", 1500000);
		Employee emp2 = new Employee(101, "Nadeem khan", 1200000);
		Employee emp3 = new Employee(101, "Md Salman", 1900000);
		
		TreeSet<Employee> employees = new TreeSet<Employee>();
		
		employees.add(emp1);
		employees.add(emp2);
		employees.add(emp3);
		
		for (Employee employee : employees) {
			System.out.println("Name : "+employee.name+" Salary : "+employee.salary);
		}
	}
}
