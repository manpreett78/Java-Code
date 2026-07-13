//write a program on Contains All method in the Collection class.
package Collection;

import java.util.ArrayList;
import java.util.Collection;

public class Assignment178 {
	public static void main(String[] args) {
		Collection<Integer> a1 = new ArrayList<Integer>();
		Collection<Integer> a2 = new ArrayList<Integer>();
		a1.add(100);
		a1.add(200);
		a1.add(300);
		a1.add(400);
		a2.add(500);
		System.out.println(a1);
		System.out.println(a2);
		a1.addAll(a2);
		System.out.println(a1);
		boolean b1 = a1.containsAll(a2);
		System.out.println(b1);
		
	}

}
