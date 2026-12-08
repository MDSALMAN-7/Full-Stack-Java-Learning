package com.set.treesetC1;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetExample {
	public static void main(String[] args) {
		Set<String> set = new TreeSet<String>(); // O(log N)
		
		set.add("BLR");
		set.add("Delhi");
		set.add("Patna");
		set.add("Munger");
		set.add("Hyderabad");
		
		System.out.println(set);
	}
}
