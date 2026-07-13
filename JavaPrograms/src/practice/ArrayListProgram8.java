package practice;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class ArrayListProgram8 {
	
	public static void main(String[] args) {
		
		ArrayList<Double> a1 = new ArrayList<Double>();
		a1.add(963.96);
		a1.add(1000.7);
		a1.add(96.96);
		a1.add(92.96);
		a1.add(2.96);
		System.out.println(a1);
		
		Iterator<Double> d1 = a1.iterator();
		System.out.println("Iteration through Iterator :");
		while(d1.hasNext())
		{
			System.out.println(d1.next());
		}
		
		ListIterator<Double> d2 = a1.listIterator();
		System.out.println("Forward iteration through listiterator");
		
		while (d2.hasNext())
		{
			System.out.println(d2.next());
		}
		System.out.println("Backward iteration through listiterator");
		
		while(d2.hasPrevious())
		{
			System.out.println(d2.previous());
		}
		}

}
