//write a program on isempty method in the Collection class.
package Collection;

import java.util.ArrayList;
import java.util.Collection;

public class Assignment176 {
	public static void main(String[] args) {
		Collection<Double> d1 = new ArrayList<Double>();
		d1.add(123.33);
		d1.add(213.23);
		boolean b1 = d1.isEmpty();
		System.out.println(b1);
		d1.clear();
		System.out.println(d1);
		b1 = d1.isEmpty();
		System.out.println(b1);
				
	}

}
