//write a program on Contains method in the Collection class.
package Collection;

import java.util.ArrayList;
import java.util.Collection;

public class Assignment177 {
	public static void main(String[] args) {
		Collection<String> s1 = new ArrayList<String>();
		s1.add("Automation testing");
		s1.add("Smoke Testing");
		s1.add("API Testing");
		s1.add("regression testing");
		System.out.println(s1);
		boolean b1 = s1.contains("API Testing");
		System.out.println(b1);
	}

}
