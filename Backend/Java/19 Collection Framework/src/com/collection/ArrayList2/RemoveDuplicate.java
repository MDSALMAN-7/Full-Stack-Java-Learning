package com.collection.ArrayList2;

import java.util.ArrayList;

public class RemoveDuplicate {
	
	public static void main(String[] args) {
		ArrayList<Integer> numbers = new ArrayList<Integer>();
		numbers.add(10);
		numbers.add(20);
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(20);
		numbers.add(40);
		
		System.out.println("Before removing duplicate : "+numbers);
		
		
		
		for(int i = 0; i<numbers.size(); i++) {
			int count = 0;
			for(int j= 0; j<numbers.size(); j++) {
				if(numbers.get(i).equals(numbers.get(j))) {
					count++;
					if(count>=2) {
						numbers.remove(j);
					}
				}
			}
		}
		
		System.out.println(numbers);
	}

}
