package practice;

import java.util.Scanner;

public class ExampleClass {
	
	public static void main(String[] args) {
		
	Scanner s1 = new Scanner(System.in);
	System.out.println("Enter the value of r");
	int r = s1.nextInt();
	double area = Math.PI*r*r;
	System.out.println(area);
	s1.close();
	
	Object o1 = new ExampleClass();

	}

}
