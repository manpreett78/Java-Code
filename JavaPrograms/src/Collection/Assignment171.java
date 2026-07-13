//WAP on collection concept with the help of Upcasting on Different Data types (Int, Char, Double, string etc.) with different methods like Add, Remove, Contains.
package Collection;

import java.util.ArrayList;
import java.util.Collection;

public class Assignment171 {
	public static void main(String[] args) {
		Collection<Object> o1 = new ArrayList<Object>();
		o1.add(200);
		o1.add('T');
		o1.add('B');
		o1.add(300);
		o1.add(1000.7);
		o1.add(2000.7);
		o1.add("Manpreet");
		o1.add("Manish");
		
		System.out.println(o1);
		
		//Contains Method
		boolean b1 = o1.contains("Manpreet");
		System.out.println(b1);
		
		//Remove Method
		o1.remove('T');
		System.out.println(o1);
		
	}

}
