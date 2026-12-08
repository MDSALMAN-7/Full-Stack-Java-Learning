package com.set.linkedhashsetPR;

import java.util.LinkedHashSet;

public class MovieTicketLine {
	public static void main(String[] args) {
		LinkedHashSet<String> customer = new LinkedHashSet<String>();
		
		customer.add("Rahul");
		customer.add("Amit");
		customer.add("Rahul");
		customer.add("Amit");
		customer.add("Neha");
		customer.add("Puja");
		
		System.out.println(customer);
	}
}
