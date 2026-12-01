package com.set.basic;

import java.util.HashSet;

public class SpreadHashCode {
	public static void main(String[] args) {
		
		String element = "Blr";
		int hash = element.hashCode();
		System.out.println(hash);
		
		// bitwise AND Operator hash & (N-1) --> 65864 & 15 --> 0 to 15 --> 4th
		
		int spreadHash = hash^(hash>>>16);
		System.out.println("SpreadHash"+spreadHash);
		
		int index = spreadHash & 15;  // till java 7
		System.out.println(index);  
		
		// Default capcity : 16 (0 to 15)
		HashSet<String> set = new HashSet<String>(16);
		set.add("Blr");
		set.add("RCB");
		set.add("Royal");
		set.add("Csk");
		
		System.out.println(set);
	}
}
