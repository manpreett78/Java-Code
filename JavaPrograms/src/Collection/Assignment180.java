// write a program on Remove All method in the Collection class.
package Collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

public class Assignment180 {
	public static void main(String[] args) {
		Collection<Integer> a1 = new ArrayList<>(Arrays.asList(10,20,30,40,50));
		System.out.println(a1);
		boolean b1 = a1.isEmpty();
		System.out.println(b1);
		a1.removeAll(a1);
		b1 = a1.isEmpty();
		System.out.println(b1);
		
	}

}
