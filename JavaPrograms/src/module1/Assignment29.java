//Write a program on both method overloading and constructor overloading
package module1;

public class Assignment29 {
	static void add(int a, int b)
	{
		int sum= a+b;
		System.out.println("The sum of two integer numbers is :" + sum);
	}
	
	static void add(int a, int b, int c)
	{
		int sum1 = a+b+c;
		System.out.println("The sum of three integer numbers is :" + sum1);
	}
	
	void add(float a, float b)
	{
		float sum2 = a+b;
		System.out.println("The sum of 2 float numbers is :" + sum2);
	}

	Assignment29(int a, int b)
	{
		System.out.println("I am constructor number 1");
	}
	
	Assignment29(int a, int b, int c)
	{
		System.out.println("I am constructor number 2");
	}
	
	Assignment29( float a, float b)
	{
		System.out.println("I am constructor number 3");
	}
	
	public static void main(String[] args) {
		new Assignment29(100,299);
		new Assignment29(10,20,30);
		new Assignment29(15.55f, 24.83f);
		add(20,30);
		add(300,400,500);
		Assignment29 a1= new Assignment29(15.5f,20.5f);
		a1.add(15.5f, 20.5f);
		
	}
}
