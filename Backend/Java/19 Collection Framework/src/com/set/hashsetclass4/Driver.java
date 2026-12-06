package com.set.hashsetclass4;

import java.util.HashSet;

public class Driver {
	public static void main(String[] args) {
		String name = "Salman";
		String name2 = "Salman";

//		System.out.println(name.equals(name2));

		Customer c1 = new Customer("MD", "Salman", "salman.mca@gmail.com");
		Customer c2 = new Customer("Aashif", "Panari", "aashifpanari@gmial.com");
		Customer c3 = new Customer("Kamdev", "Ayyash", "ayyashiontop@gmail.com");
		Customer c4 = new Customer("MD", "Salman", "salman.mca@gmail.com");
		System.out.println(c1.equals(c4) + " "+c1.hashCode()+" "+c4.hashCode());

		HashSet<Customer> set = new HashSet<Customer>();
		set.add(c1);
		set.add(c2);
		set.add(c3);
		set.add(c4);

		System.out.println(set.size());
	}
}

class Customer {
	String firstName;
	String lastName;
	String email;

	public Customer(String firstName, String lastName, String email) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
	}

	@Override
	public boolean equals(Object obj) {
		Customer c = (Customer) obj;
		return c.firstName.equals(this.firstName) & c.lastName.equals(this.lastName) & c.email.equals(this.email);
	}
	
	//Overriding hashCode now()
	@Override 
	public int hashCode() {
		return this.firstName.hashCode() + this.lastName.hashCode() + this.email.hashCode();
	}
}
