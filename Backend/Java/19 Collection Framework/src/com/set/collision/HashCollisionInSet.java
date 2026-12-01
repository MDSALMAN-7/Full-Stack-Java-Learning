package com.set.collision;

import java.util.HashSet;

public final class HashCollisionInSet {
	public static void main(String[] args) {
		HashSet<String> set = new HashSet<String>();
		
		set.add("FB");
		set.add("Ea");
		
		System.out.println(set);
        System.out.println(set.size());
        
        String s1 = "FB";
        String s2 = "Ea";
        
     // Printing the hash code of both Strings
        System.out.println("Hash code of FB: " + s1.hashCode());
        System.out.println("Hash code of Ea: " + s2.hashCode());
        
     // Checking whether both Strings are equal
        System.out.println("Are both Strings equal? " + s1.equals(s2));
		
		
	}
}
