package com.set.hashsetclass2;

import java.util.HashSet;

public class Sets {
	public static void main(String[] args) {
		HashSet<String> set = new HashSet<String>();
		
		set.add("BRL");
		set.add("DL");
		set.add("Pune");
		set.add("HYD");
		set.add("CH");
		
		set.contains(2);
		
//		System.out.println(set.contains());
		
		System.out.println(set);
		
	}
}

// hash collision check karna h

