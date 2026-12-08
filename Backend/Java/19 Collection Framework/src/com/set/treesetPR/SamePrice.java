package com.set.treesetPR;

import java.util.TreeSet;

class Mobile implements Comparable<Mobile>{
	String model;
	int price;
	public Mobile(String model, int price) {
		super();
		this.model = model;
		this.price = price;
	}
	@Override
	public int compareTo(Mobile m) {
		// TODO Auto-generated method stub
		return Integer.compare(this.price, m.price) + this.model.compareTo(m.model);
	}
	
}

public class SamePrice {
	public static void main(String[] args) {
		Mobile mob1 = new Mobile("MOTO 70 fusion", 34999);
		Mobile mob2 = new Mobile("Redmi Note 17 pro", 34999);
		Mobile mob3 = new Mobile("Iphone 18", 84999);
		
		TreeSet<Mobile> mobiles = new TreeSet<Mobile>();
		mobiles.add(mob1);
		mobiles.add(mob2);
		mobiles.add(mob3);
		
		for(Mobile mobile : mobiles) {
			System.out.println("Mobile "+mobile.model +" and Price is : "+mobile.price);
		}
		System.out.println(mobiles.size());
		
	}
}
