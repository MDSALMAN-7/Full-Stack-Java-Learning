package com.set.hashset;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {
	public static void main(String[] args) {
		HashSet<String> products = new HashSet<String>();
		
		products.add("Laptop"); // Adding electronic products to the HashSet
		products.add("Smartphone"); 
		products.add("Tablet"); 
		products.add("Smartphone"); 
		products.add("Headhones");
		
		Iterator<String> itr = products.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
	}
}
 