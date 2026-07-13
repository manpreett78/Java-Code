package Collection;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

public class VectorExample2 {
	public static void main(String[] args) {
		Vector<String> v1 = new Vector<String>();
		v1.addElement("Manish");
		v1.addElement("Ranjan");
		v1.addElement("Upmanyu");
		System.out.println(v1);
		//Iterator<String> it = v1.listIterator();
		Enumeration<String> e1 = v1.elements();
		while(e1.hasMoreElements())
		{
			System.out.println(e1.nextElement());
		}
	}

}
