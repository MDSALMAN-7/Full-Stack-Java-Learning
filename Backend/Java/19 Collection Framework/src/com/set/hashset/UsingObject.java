package com.set.hashset;

import java.util.HashSet;

public class UsingObject {
	public static void main(String[] args) {
		UsingObject1 uo1 = new UsingObject1("Salman",1);
		UsingObject1 uo2 = new UsingObject1("Suraj",1);
		UsingObject1 uo3 = new UsingObject1("Sonu",1);
		UsingObject1 uo4 = new UsingObject1("Kamdev",1);
		
		HashSet<UsingObject1> set = new HashSet<>();
		
		set.add(uo1);
		set.add(uo2);
		set.add(uo3);
		set.add(uo4);
		
		System.out.println(set);
		
	}
}
