package com.difference;

import java.util.ArrayList;

public class ArrayListDemo {
	public static void main(String[] args) {
		ArrayList<Integer> numbers = new ArrayList<Integer>();
		
		  // Adding elements
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        
        // Accessing element directly using index
        System.out.println("Element by index : "+numbers.get(2));
        
        // inserting 
        numbers.add(2,13);
        
        System.out.println(numbers);
        
        numbers.remove(1);
        
        System.out.println(numbers);
	}
}
