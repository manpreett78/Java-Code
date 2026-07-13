//Write a program to show all avaliable remove functions in ArrayList
package Collection;

import java.util.ArrayList;

public class Assignment167 {
	public static void main(String[] args) {
		ArrayList<Double> a1 = new ArrayList<Double>();
		a1.add(100.7);
		a1.add(200.7);
		a1.add(300.7);
		a1.add(400.7);
		a1.add(500.7);
		System.out.println(a1);
		
		
		ArrayList<Double> a2 = new ArrayList<Double>();
		a2.add(10.5);
		a2.add(20.5);
		a2.add(30.5);
		System.out.println(a2);
		
		a1.addAll(a2);
		System.out.println(a1);
		
		a1.removeAll(a2);
		System.out.println(a1);
		
		a1.remove(500.7);
		System.out.println(a1);
		
		a2.remove(1);
		System.out.println(a2);
		
		a2.removeFirst();
		System.out.println(a2);
		
		a1.removeLast();
		System.out.println(a1);
		
	}
}

