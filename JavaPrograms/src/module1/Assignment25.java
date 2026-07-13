//Write a program to create a class consist of static , non static and constructor method and call each of them in a non parameterized way
package module1;

public class Assignment25 {
	
	static void add()
	{
		int a = 300;
		int b= 400;
		int sum = a+b;
		System.out.println("The addition of two numbers is :" + sum);
	}
	
	void sub()
	{
		int a = 500;
		int b = 100;
		int res = a-b;
		System.out.println("The difference of two numbers is :" + res);
				
	}
	
	Assignment25()
	{
		System.out.println("I am the constructor of this program");
	}

	public static void main(String[] args) {
		Assignment25 a1 = new Assignment25();
		a1.sub();
		add();
		
	}
}
