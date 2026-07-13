//Write a program for static and non static global variables and utilize them in both static and non static methods
package module1;

public class Assignment37 {
	static int a = 200;
	int b = 100;
	
	static void add()
	{
		Assignment37 a1 = new Assignment37();
		int sum = a + a1.b;
		System.out.println("The sum of two global variables used in static method is :" + sum);
	}
	
	void mul()
	{
		int mult = a * b;
		System.out.println("The multiplication of two numbers is :" +mult);
	}
	
	public static void main(String[] args) {
		Assignment37 a1 = new Assignment37();
		System.out.println("The global static variable is :" + a);
		System.out.println("The global instance variable is :" +a1.b);
		add();
		a1.mul();
	}

}
