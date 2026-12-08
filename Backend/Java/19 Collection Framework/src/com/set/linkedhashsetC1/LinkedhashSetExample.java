package com.set.linkedhashsetC1;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedhashSetExample {
	public static void main(String[] args) {
		Set<String> set = new LinkedHashSet<String>();
		
		set.add("BLR");
		set.add("Delhi");
		set.add("Hyd");
		set.add("Patna");
		set.add("Hyd");
		set.add("CH");
		
		System.out.println(set);
	}
}
