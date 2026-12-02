
/*Q3. Check Element
Create a HashSet of employee names:

Salman, Rahul, Aman, Arjun, Salman

Check whether "Rahul" and "Zaid" are present.

Hint: Use contains().*/

package com.set.hashset;

import java.util.HashSet;

public class CheckElement {
	public static void main(String[] args) {
		HashSet<String> name = new HashSet();
		
		name.add("Salman");
		name.add("Kamdev");
		name.add("Aman");
		name.add("Aakash");
		name.add("Salman");
		
		
		
		System.out.println(name.contains("Salmaan") || name.contains("Amaan"));
		
	}
}
