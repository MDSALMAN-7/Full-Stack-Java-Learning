package com.set.hashset;

import java.util.HashSet;

public class Loop {
	public static void main(String[] args) {
		HashSet<String> cars = new HashSet<>();
		
		cars.add("BMW");
		cars.add("Ford");
		cars.add("BMW");
		cars.add("Tata");
		cars.add("Honda");
		
		for(String i : cars) {
			System.out.println(i);
		}
	}
}
