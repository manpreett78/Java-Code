//Write a program on method overloading with 5 static and 5 non static methods
package module1;

public class Assignment24 {

	static void max(int a, int b)
	{
		int max1 = Math.max(a, b);
		System.out.println("The maximum between two integer numbers is :" + max1);
	}
	
	static void max(int a, int b, float c)
	{
		if (a>b && a>c)
		{
			System.out.println("a is greater :" + a);
		}
		else if( b> a && b>c)
		{
			System.out.println("b is greater :" + b);
		}
		else
		{
			System.out.println("c is greater :" + c);
		}
	}
	
	static void max(int a, float b, float c)
	{
		if (a>b && a>c)
		{
			System.out.println("a is greater :" + a);
		}
		else if( b> a && b>c)
		{
			System.out.println("b is greater :" + b);
		}
		else
		{
			System.out.println("c is greater :" + c);
		}
	}
	
	static void max(float a, float b, float c)
	{
		if (a>b && a>c)
		{
			System.out.println("a is greater :" + a);
		}
		else if( b> a && b>c)
		{
			System.out.println("b is greater :" + b);
		}
		else
		{
			System.out.println("c is greater :" +c);
		}
	}
	
	static void max(float a, float b)
	{
		float max2 = Math.max(a, b);
		System.out.println("The maximum between two float numbers is :" + max2);
	}
	
	void max(double a, double b)
	{
		double max3 = Math.max(a, b);
		System.out.println("The maximum between two double numbers is :" + max3);
	}
	
	void max(long a, long b)
	{
		long max4 = Math.max(a, b);
		System.out.println("The maximum between two long numbers is :" + max4);
	}
	
	void max(int a,int b, long c )
	{
		if (a>b && a>c)
		{
			System.out.println("a is greater :" + a);
		}
		else if (b>a && b>c)
		{
			System.out.println("b is greater :" + b);
		}
		else
		{
			System.out.println("c is greater :" + c);
		}
	}
	
	void max(int a, long b, long c)
	{
		if (a>b && a>c)
		{
			System.out.println("a is greater :" + a);
		}
		else if (b>a && b>c)
		{
			System.out.println("b is greater :" + b);
		}
		else
		{
			System.out.println("c is greater :" + c);
		}
	}
	
	void max(long a, long b, long c)
	{
		if (a>b && a>c)
		{
			System.out.println("a is greater :" + a);
		}
		else if (b>a && b>c)
		{
			System.out.println("b is greater :" + b);
		}
		else
		{
			System.out.println("c is greater :" + c);
		}
	}
	
	public static void main(String[] args) {
		max(20, 30);
		max(15.55f, 2.556f);
		max(10.55f, 25.55f, 20.456f);
		max(50, 25.55f, 75.55f);
		max(100, 50, 25.55f);
		Assignment24 a1 = new Assignment24();
		a1.max(25.55567, 15.5556);
		a1.max(50000l, 7000000l);
		a1.max(100, 200, 50l);
		a1.max(100, 20000l, 500000l);
		a1.max(5000000l, 4000l, 600000l);
	}
}
