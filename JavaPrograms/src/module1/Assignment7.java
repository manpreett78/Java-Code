//Write a program to create static methods along with a main method that performs addition, substraction, multiplication, division and modulas
package module1;

public class Assignment7 {
	
	static void add( int a, int b)
	{
		int sum = a + b;
		System.out.println("The sum of two numbers is:" +sum);
	}

	static void sub(double a, float b)
	{
		double diff = a - b;
		System.out.println("The difference of two numbers is:" +diff);
	}
	
	static void mult(int a, float b)
	{
		float multiply = a * b;
		System.out.println("The multiplication of two numbers is:" +multiply);
	}
	
	static void div(float a, float b)
	{
		float division = a / b;
		System.out.println("The division of two numbers is:" +division);
	}
	
	static void mod(float a, int b)
	{
		float modulas = a % b;
		System.out.println("The remainder of the modulas operation between two numbers is:" +modulas);
	}
	
	public static void main(String[] args) {
		System.out.println("This is the main method");
		add(10, 20);
		sub(15.256, 5.25f);
		mult(10, 15.6f);
		div(15.5f, 5.0f);
		mod(15.5f, 5);
		
	}
}
