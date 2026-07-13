//Write a program to show all avaliable add functions of arraylist
package Collection;

import java.util.ArrayList;

public class Assignment166 {
	public static void main(String[] args) {
		ArrayList<Integer> a1 = new ArrayList<Integer>();
		a1.add(100);
		a1.add(150);
		a1.add(200);
		a1.add(250);
		a1.add(300);
		System.out.println(a1);
		
		a1.add(1,50);
		System.out.println(a1);
		
		a1.addAll(a1);
		System.out.println(a1);
		
		a1.addAll(3, a1);
		System.out.println(a1);
		a1.addFirst(25);
		System.out.println(a1);
		a1.addLast(500);
		System.out.println(a1);
	}

}
