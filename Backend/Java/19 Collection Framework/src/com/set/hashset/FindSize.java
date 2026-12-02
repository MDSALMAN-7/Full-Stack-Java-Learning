
/*Q2. Find Size
Create a HashSet<Integer> and add the following numbers:

10, 20, 30, 40, 10, 20, 50

Print the size of the HashSet.

Hint: Use size().*/

package com.set.hashset;

import java.util.HashSet;

public class FindSize {
	public static void main(String[] args) {
		HashSet<Integer> num = new HashSet();
		
		num.add(10);
		num.add(20);
		num.add(30);
		num.add(40);
		num.add(10);
		num.add(20);
		num.add(50);
		
		System.out.println(num.size());
	}
}
