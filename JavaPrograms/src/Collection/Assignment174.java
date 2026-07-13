//write a program on add All method in the Collection class .
package Collection;

import java.util.ArrayList;
import java.util.Collection;
public class Assignment174 {
	public static void main(String[] args) {
		Collection <Integer> o1 = new ArrayList<Integer>();
		Collection <Integer> o2 = new ArrayList<Integer>();
		
		o1.add(200);
		o1.add(300);
		o2.add(20);
		o2.add(30);
		System.out.println(o1);
		System.out.println(o2);
		o1.addAll(o2);
		
		System.out.println(o1);
	}

}
