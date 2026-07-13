//Write a program to create 3 Non Static non parameterized methods and call them in main method with a single reference variable.
package module1;

public class Assignment15 {
	
	void add()
	{
		int a = 200;
		int b = 40;
		int sum = a+b;
		System.out.println("The sum of two numbers is :" +sum);
	}
	
	void sub()
	{
		float f = 15.75f;
		float g = 12.24f;
		float res = f - g;
		System.out.println("The substraction of two numbers is :" +res);
	}
	
	void multiply()
	{
		double d1 = 20.55;
		double d2 = 4.55;
		double mul = d1*d2;
		System.out.println("Multiplication of two numbers is :" +mul);
	}

	public static void main(String[] args) {
		
		Assignment15 a1 = new Assignment15();
		a1.add();
		a1.sub();
		a1.multiply();
	}
}
