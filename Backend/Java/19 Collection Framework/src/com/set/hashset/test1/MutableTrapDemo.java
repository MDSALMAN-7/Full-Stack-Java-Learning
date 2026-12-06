package com.set.hashset.test1;

import java.util.HashSet;

public class MutableTrapDemo {

	public static void main(String[] args) {
		Student s1 = new Student("Salman");

		HashSet<Student> set = new HashSet<Student>();
		set.add(s1);

		// 1. Pehle check kiya: "Salman" ke hashCode wale dabbe mein mil gaya
		System.out.println(set.contains(s1)); // Output: true

		// 2. Ab HashSet mein daalne ke baad naam change kar diya
		s1.name = "Suraj";

		// 3. Dobara check kiya: Ab Java "Suraj" ke naye hashCode wale dabbe mein
		// dhoondhega
		System.out.println(set.contains(s1)); // Output: false (Object kho gaya!)
		System.out.println(set.size()); // Output: 1 (Andar abhi bhi hai)
	}
}

class Student {
	String name;

	public Student(String name) {
		super();
		this.name = name;
	}

	@Override
	public boolean equals(Object obj) {
		Student s = (Student) obj; // Simple Downcasting
		boolean result = s.name.equals(this.name);
		return result;
	}

	@Override
	public int hashCode() {
		int hash = this.name.hashCode();
		return hash;
	}

}
