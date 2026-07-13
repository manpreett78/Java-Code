//write a program on Remove method in the Collection class.
package Collection;

import java.util.ArrayList;
import java.util.Collection;

public class Assignment179 {
	public static void main(String[] args) {
		Collection<Double> a1 = new ArrayList<Double>();
		a1.add(200.7);
		a1.add(300.7);
		a1.add(400.7);
		a1.add(500.7);
		a1.add(600.7);
		System.out.println(a1);
		a1.remove(500.7);
		System.out.println(a1);
	}

}
