//Write a program to call 3 static parameterized methods inside main method
package module1;

public class Assignment4 {

	static void add(int a, int b)
	{
		int sum = a + b;
		System.out.println("The sum of numbers are:" +sum);
	
	}
	
	static void sub(double a, int b)
	{
		double diff = a - b;
		System.out.println("The difference between numbers are:" +diff);
		
	}
	
	static void mult(int a, float b)
	{
		float multiply = a * b;
		System.out.println("The multiplication of numbers are:" +multiply);
	}
	
	public static void main(String[] args) {
		System.out.println("This is a Main Method");
		add(20, 30);
		sub(25.556, 10);
		mult(10, 10.5f);
		
	}
}
