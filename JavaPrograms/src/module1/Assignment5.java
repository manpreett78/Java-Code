//Write a program with combination of 2 static parameterized and 2 non parameterized methods and try calling all of them in main method


package module1;

public class Assignment5 {
	static void add(int a, int b)
	{
		int sum = a + b;
		System.out.println("The sum of two numbers is :" +sum);
	}
	
	static void sub(int a, int b)
	{
		int diff = a - b;
		System.out.println("The difference between two numbers is :" +diff);
		
	}
	
	static void mult()
	{
		double a = 15.55;
		float b = 7.25f;
		double multiply = a * b;
		System.out.println("The multiplication of two numbers is :" +multiply);
	}

	static void div()
	{
		float a = 15.5f;
		float b = 7.5f;
		float division = a / b;
		System.out.println("The division of two numbers is :" +division);
	}
	
	public static void main(String[] args) {
		System.out.println("This is a Main Method");
		add(10, 20);
		sub(30, 20);
		mult();
		div();
	}
}
