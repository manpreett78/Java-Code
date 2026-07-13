package practice;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ConListToSet {
	public static void main(String[] args) {
		List<String> l1 = new ArrayList<String>();
		l1.add("Ram");
		l1.add("Shyam");
		l1.add("Raman");
		l1.add("Virat");
		l1.add("Rohit");
		l1.add("Shyam");
		l1.add("Raman");
		System.out.println(l1);
		
		Set<String> s1 = new HashSet<String>(l1);
		System.out.println(s1);
	}

}
