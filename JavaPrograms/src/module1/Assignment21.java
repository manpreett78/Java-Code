//Write a program to call 3 parameterized non static method overloading
package module1;

public class Assignment21 {
	
	void add (int a, int b)
	{
		int sum = a+b;
		System.out.println("The sum of two integer numbers are :" +sum);
	}
	
	void add (int a, float b)
	{
		float sum1 = a+b;
		System.out.println("The sum of two numbers, integer and float is :" + sum1);
	}
	
	void add (double a, double b, double c)
	{
		double sum2 = a+b+c;
		System.out.println("The sum of three numbers which are declared double are :" + sum2);
	}

	public static void main(String[] args) {
		Assignment21 a1 = new Assignment21();
		a1.add(100, 200);
		a1.add(200, 55.35f);
		a1.add(15.55, 16.66, 17.777);
	}
}
