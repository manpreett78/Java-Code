//write a program on List Interface for ListIterator() of forward Iteration and Backward Iteration and Iterator() also.
package Collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class Assignment183 {
	public static void main(String[] args) {
		List<Integer> l1 = new ArrayList<Integer>();
		l1.add(100);
		l1.add(200);
		l1.add(300);
		l1.add(400);
		l1.add(500);
		l1.add(600);
		l1.add(700);
		l1.add(800);
		l1.add(900);
		l1.add(1000);
		System.out.println("Printing the objects added in the list :" +l1);
		
		Iterator<Integer> i1 = l1.iterator();
		while (i1.hasNext())
		{
			System.out.println("Iterating the list objects using Iterator :" + i1.next());
		}
		
		ListIterator<Integer> i2 = l1.listIterator();
		while (i2.hasNext())
		{
			int num = i2.next();
			if (num ==600)
			{
				i2.remove();
				
			}
			System.out.println(l1);
		}
		while (i2.hasPrevious())
		{
			System.out.println(i2.previous());
		}
	}

}
