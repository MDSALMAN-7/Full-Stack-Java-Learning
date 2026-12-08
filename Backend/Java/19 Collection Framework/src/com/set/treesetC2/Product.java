package com.set.treesetC2;

// Product's Objects are not comparable
public class Product implements Comparable<Product> {
	String dishName;
	String type;
	public Product(String dishName, String type) {
		super();
		this.dishName = dishName;
		this.type = type;
	}
	
	@Override
	public int compareTo(Product p) {
		System.out.println("comparing(new) : "+this.dishName+ " ,against(excisting) : "+p.dishName);
		System.out.println("result is : "+this.dishName.compareTo(p.dishName));
		return this.dishName.compareTo(p.dishName);
	}
	
	
	
}
