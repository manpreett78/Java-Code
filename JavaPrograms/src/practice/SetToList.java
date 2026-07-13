package practice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SetToList {
	public static void main(String[] args) {
		Set<String> s1 = new HashSet<String>();
		s1.add("Ram");
		s1.add("Shyam");
		s1.add("Rohit");
		s1.add("Virat");
		s1.add("Ram");
		System.out.println(s1);
		
		List<String> l1 = new ArrayList<String>(s1);
		l1.add("Ram");
		System.out.println(l1);
		boolean b1 =l1.isEmpty();
		System.out.println(b1);
		int count = l1.size();
		System.out.println(count);
		System.out.println(Collections.frequency(l1, "Ram"));
		Collections.sort(l1);
		System.out.println(l1);
		Collections.reverse(l1);
		System.out.println(l1);
		System.out.println(Collections.max(l1));
		System.out.println(Collections.min(l1));
		boolean b2 = l1.contains("Ram");
		System.out.println(b2);
	}

}
