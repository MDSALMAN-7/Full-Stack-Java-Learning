package com.set.linkedhashsetPR;

import java.util.LinkedHashSet;

class Customer{
	Integer id;
	String name;
	public Customer(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
	@Override
	public boolean equals(Object obj) {
		Customer c = (Customer) obj;
		return this.id==c.id && this.name == c.name;
	}
	@Override
	public int hashCode(){
		return this.id.hashCode() + this.name.hashCode();
	}
	
	
}

public class CustomObject {
	public static void main(String[] args) {
		Customer c1 = new Customer(101, "Kamdev");
		Customer c2 = new Customer(102, "Suraj");
		Customer c3 = new Customer(103, "Kuwar");
		
		LinkedHashSet<Customer> customers = new LinkedHashSet<Customer>();
		
		customers.add(c1);
		customers.add(c2);
		customers.add(c3);
		
		System.out.println(customers.size());
//		System.out.println(customers);
		for(Customer cs : customers) {
			System.out.println(cs.name);
		}
	}
}
