package Collection;

import java.util.HashMap;
import java.util.Map;

public class MapBehaviour1 {
	public static void main(String[] args) {
		Map<Integer, String> m1 = new HashMap<Integer, String>();
		m1.put(1000, "ravi");
		m1.put(2000, "Satish");
		m1.put(1000, "ravi");
		m1.put(4000, null);
		m1.put(5000, null);
		System.out.println(m1);
		
		Map<Integer, String> m2 = new HashMap<Integer, String>();
		m2.put(100, "Leena");
		m2.put(200, "gagan");
		m2.put(300, "nimesh");
		m2.put(400, "Advait");
		System.out.println(m2);
		m1.putAll(m2);
		System.out.println(m1);
		
		boolean b1 = m1.equals(m2);
		System.out.println(b1);
		
		boolean b2 = m1.containsKey(8000);
		System.out.println(b2);
		
		boolean b3 = m1.containsValue("gagan");
		System.out.println(b3);
		
		
		
		
	}

}
