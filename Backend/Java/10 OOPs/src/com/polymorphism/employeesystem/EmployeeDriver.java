package com.polymorphism.employeesystem;

class Employee {
	public void markIn() {
		System.out.println("Employee.markIn()....Employee Marking IN");
	}
}

class HRManager extends Employee {
	
	// Here we are achieving overriding
	@Override 
	public void markIn() {
		System.out.println("HRManager.markIn()....Employee Marking IN");
	}
}

public class EmployeeDriver {
	public static void main(String[] args) {
//		Employee e1 = new Employee();
//		e1.markIn();
//		
		Employee e2 = new HRManager();
		//e2.markIn();  // same method will behave differently based on the acutal object
		//1. At the time of compilation, it will check the method's exists in class Employee.
		// 2. at the time fo execution(While running). it will call the method on actual object
		
		
		HRManager hrm = (HRManager) e2; // Explicit down-casting
		hrm.markIn();
		
	}
	
}
