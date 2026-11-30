package com.linkedlist.basic;

import java.util.LinkedList;

public class LinkedListExample {
	public static void main(String[] args) {
		// creating LinkedList which can store an elements.
		
		// 
		
		LinkedList<String> list = new LinkedList<String>();
		
		// storing elements 
		list.add("Blr");
		list.add("DL");
		list.add("MUM");
		list.add("AHM");
		list.add("HYD");
		list.add("Patna");
		
		list.add("Patna");
		list.add(2,"gg");
		
		System.out.println(list);
		
	}
}
