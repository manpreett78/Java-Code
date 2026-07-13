//Write a program to call 3 paramaterized static method overloading
package module1;

public class Assignment20 {
	static void add(int a, int b)
	{
		int sum1 = a + b;
		System.out.println("The sum of 2 integer numbers is :" + sum1);
	}
	
	static void add(float a, float b)
	{
		float sum2 = a+b;
		System.out.println("The sum of 2 float numbers is :" + sum2);
	}
	
	static void add( double a, int b)
	{
		double sum3 = a + b;
		System.out.println("The sum of two numbers which are double and int are :" + sum3);
	}
	
	public static void main(String[] args) {
		add(30, 40);
		add(10.5f, 10.5f);
		add(100.75656, 100);
	}

}
