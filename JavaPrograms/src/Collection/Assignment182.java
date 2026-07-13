//write a program on List Methods from add() to size() in the List Class
package Collection;

import java.util.ArrayList;
import java.util.List;

public class Assignment182 {
	public static void main(String[] args) {
		List<String> l1 = new ArrayList<String>();
		l1.add("Virat");
		l1.add("Rohit");
		l1.add("Shreyas");
		l1.add("Jasprit");
		System.out.println(l1);
		
		l1.add(1, "Mahendra"); //add (int , object) method
		System.out.println("After adding using add method :" + l1);
		System.out.println(l1.get(2)); //Get Method
		
		l1.set(0, "K L Rahul"); //Set Method
		System.out.println(l1);
	
		l1.remove("Shreyas"); //remove (Object o) method
		System.out.println(l1);
		
		l1.remove(0); //remove (index)
		System.out.println(l1);
		
		System.out.println(l1.contains("Jasprit")); //contains method
		
		System.out.println(l1.indexOf("Rohit")); //IndexOf method
		boolean b1 = l1.isEmpty(); //isEmpty() method
		System.out.println(b1);
		System.out.println(l1.size()); //size method
		
		 
	}

}
