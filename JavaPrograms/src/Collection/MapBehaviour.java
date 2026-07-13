package Collection;

import java.util.HashMap;
import java.util.Map;



public class MapBehaviour {
	public static void main(String[] args) {
		Map<Integer, String> m1 = new HashMap<Integer, String>();
		m1.put(1000, "Ram");
		m1.put(2000, "Shyam");
		m1.put(3000, "Ravi");
		m1.put(4000, "ganesh");
		m1.put(5000, "Naveen");
		System.out.println(m1);
		m1.putIfAbsent(6000, "Satish");
		System.out.println(m1);
		
	}

}
