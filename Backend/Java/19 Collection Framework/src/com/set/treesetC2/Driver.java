package com.set.treesetC2;

import java.util.TreeSet;

public class Driver {
	public static void main(String[] args) {
		Product dish1 = new Product("Paneer Tikka", "Veg");
		Product dish2 = new Product("Paneer Tikka", "Veg");
		Product dish3 = new Product("Paneer Tikka", "Veg");
		Product dish4 = new Product("Chicken Tikka", "Non-veg");
		Product dish5 = new Product("palak Paneer", "veg");
		
		TreeSet<Product> set = new TreeSet<Product>();
		set.add(dish1);
		set.add(dish2);
		set.add(dish3);
		set.add(dish4);
		set.add(dish5);
		
		for(Product p :set) {
			System.out.println(p.dishName);
		}
		
	}
}
