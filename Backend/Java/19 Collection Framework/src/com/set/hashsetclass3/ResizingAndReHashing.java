package com.set.hashsetclass3;

import java.util.HashSet;

public class ResizingAndReHashing {
	public static void main(String[] args) {
		HashSet<String> set = new HashSet<String>();
		
		set.add("DL1");
		set.add("DL2");
		set.add("DL3");
		set.add("DL4");
		set.add("DL5");
		set.add("DL6");
		set.add("DL7");
		set.add("DL8");
		set.add("DL9");
		set.add("DL10");
		set.add("DL11");
		set.add("DL12");
		// now threshold value is 12 if any case capcacity will size will increase by it will double by 16
		System.out.println(set);
		
		// now there threshold size is greaterthen 12
		set.add("DL13");
		
		// threshold
		// rehashing and why rehashing  rehashing mai index ke liye fir se calculating hota h
		
		// Contract between equals() and hashCode() method ?
		// 1. If two objeccts are meaningfully same then hashCode must be same.
		// 2. If two different object has same has code then those object may or may not be equal
		
		
	}
}
