package com.set.basic;

class Person{
//	String name;
//
//	public Person(String name) {
//		super();
//		this.name = name;
//	}
}

public class SetHashCodeExample {
	public static void main(String[] args) {
		String company = "Dell";
		String company2 = "Lenovo";
		String d = new String("Lenovo");
		
		int hash1 = company.hashCode();
		int hash2 = company2.hashCode();
		int d2 = d.hashCode();
		
		System.out.println(hash1);
		System.out.println(hash2);
		System.out.println(d2);
		
		Person p1 = new Person();
		Person p2 = new Person();
		
		// Every object new get New has
		System.out.println(p1.hashCode());
		System.out.println(p2.hashCode());
	}
}
