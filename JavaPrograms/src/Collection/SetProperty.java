package Collection;

import java.util.HashSet;
import java.util.Set;

public class SetProperty {
	public static void main(String[] args) {
		Set s1 = new HashSet();
		s1.add("Ram");
		System.out.println(s1.hashCode());
		s1.add("Shyam");
		System.out.println(s1.hashCode());
		s1.add("Ravi");
		System.out.println(s1.hashCode());
		s1.add("ram");
		System.out.println(s1.hashCode());
		System.out.println(s1);
		
		
	}

}
