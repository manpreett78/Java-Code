//Write a program on sort method in collection class for String values .
package Collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Assignment187 {
	public static void main(String[] args) {
		List<String> s1 = new ArrayList<String>(Arrays.asList("Naveen","Ganesh", "Abhishek", "Ram","Jaskirat"));
		System.out.println(s1);
		Collections.sort(s1);
		System.out.println(s1);
	}

}
