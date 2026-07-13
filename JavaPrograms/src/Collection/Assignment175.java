//Write a Program on Clear method in the collection class.
package Collection;

import java.util.ArrayList;
import java.util.Collection;

public class Assignment175 {
	public static void main(String[] args) {
		Collection <Double> a1 = new ArrayList<Double>();
		Collection <Double> a2 = new ArrayList<Double>();
		a1.add(200.7);
		a1.add(300.7);
		a1.add(400.7);
		a2.add(10.25);
		a2.add(20.25);
		a2.add(30.25);
		System.out.println(a1);
		System.out.println(a2);
		a1.addAll(a2);
		System.out.println(a1);
		a2.clear();
		System.out.println(a1);
		System.out.println(a2);
		
		
	}

}
