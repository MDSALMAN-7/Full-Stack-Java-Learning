
/*Q4. Iterate HashSet
Create a HashSet of 5 numbers and print every number using an enhanced for loop.

Hint: for (Integer num : numbers)

package com.set.hashset;
*/
package com.set.hashset;
import java.util.HashSet;

public class IterateHashSet {
	public static void main(String[] args) {
		HashSet<Integer> num = new HashSet();
		num.add(1);
		num.add(2);
		num.add(3);
		num.add(22);
		num.add(5);
		
//		for (Integer num : numbers) {
//			System.out.println(numbers);
//		}
		System.out.println(num);
		
	}
}
