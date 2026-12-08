package com.set.treesetC1;

import java.util.TreeSet;

public class TreeSetExample2 {
	public static void main(String[] args) {
		TreeSet<Integer> integer = new TreeSet<Integer>();
		
		integer.add(1);
		integer.add(4);
		integer.add(2);
		integer.add(5);
		integer.add(3);
		
		System.out.println(integer);
	}
}
