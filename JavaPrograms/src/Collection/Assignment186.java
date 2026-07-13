//Write a program on sort method in collection class for integer values .
package Collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Assignment186 {
	public static void main(String[] args) {
		List<Integer> a1 = new ArrayList<Integer>(Arrays.asList(10,50,5,30,20,100,75,55,200));
		System.out.println(a1);
		Collections.sort(a1);
		System.out.println(a1);
		
	}

}
