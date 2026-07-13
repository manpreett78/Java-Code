package Collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class ArrayListProgram7 {
	public static void main(String[] args) {
		ArrayList<Double> a1 = new ArrayList<Double>();
		a1.add(963.96);
		a1.add(1000.7);
		a1.add(96.96);
		a1.add(92.96);
		a1.add(2.96);
		System.out.println(a1);
		
		Iterator<Double> it1 = a1.iterator();
		System.out.println("Iteration using Iterator");
		while(it1.hasNext())
		{
			Double value = it1.next();
			if (value == 96.96)
			{
				it1.remove();
			}
			
		}
		System.out.println(a1);
	
		ListIterator<Double> l1 = a1.listIterator();
		System.out.println("Iteration using ListIterator");
		while(l1.hasNext())
		{
			System.out.println(l1.next());
		}
		while(l1.hasPrevious())
		{
			System.out.println(l1.previous());
		}
	}

}
