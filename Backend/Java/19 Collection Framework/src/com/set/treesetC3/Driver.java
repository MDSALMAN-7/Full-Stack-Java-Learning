package com.set.treesetC3;

import java.util.Set;
import java.util.TreeSet;

public class Driver {
	public static void main(String[] args) {
		Set<String> set = new TreeSet<String>();
		
		set.add("Mumbai");
		set.add("Hyd");
		set.add("Bng");
		set.add("CH");
		set.add("Bng");
		
		System.out.println(set);
		System.out.println("Mumbai".compareTo("Banglore"));
	}
}
