package Collection;

import java.util.HashSet;
import java.util.Set;

public class SetProperty3 {
	public static void main(String[] args) {
		Set<String> s1 = new HashSet<String>();
		s1.add("ram");
		s1.add("shyam");
		s1.add("mohan");
		s1.add("nishant");
		s1.add(null);
		s1.add(null);
		System.out.println(s1);
	}

}
