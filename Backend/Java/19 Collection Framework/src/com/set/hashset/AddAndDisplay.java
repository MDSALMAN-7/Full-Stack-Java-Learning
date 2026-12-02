
/*Q1. Add and Display Elements
Create a HashSet of String and add 5 city names.
- Print all elements.
- Try adding one city twice.
- Observe the output.*/

package com.set.hashset;

import java.util.HashSet;

public class AddAndDisplay {
	public static void main(String[] args) {
		HashSet<String> set = new HashSet();
		
		set.add("BLR");
		set.add("HYD");
		set.add("BLR");
		set.add("CH");
		set.add("PTN");
		
		System.out.println(set);
	}
}
