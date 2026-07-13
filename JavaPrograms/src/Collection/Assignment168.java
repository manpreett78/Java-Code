//Write a program to show isEmpty() function in ArrayList
package Collection;

import java.util.ArrayList;

public class Assignment168 {
	public static void main(String[] args) {
		ArrayList<Integer> a1 = new ArrayList<>();
		a1.add(10);
		a1.add(20);
		a1.add(30);
		a1.add(40);
		a1.add(50);
		System.out.println(a1);
		a1.removeAll(a1);
		System.out.println(a1);
		boolean b1 = a1.isEmpty();
		System.out.println(b1);
		
		ArrayList<String> s1 = new ArrayList<String>();
		s1.add("Hello");
		s1.add("World");
		s1.add("Manpreet");
		System.out.println(s1);
		boolean b2 = s1.isEmpty();
		System.out.println(b2);
		
		
	}

}
