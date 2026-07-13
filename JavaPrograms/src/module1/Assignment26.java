//Write a program to create a class which consist of static, non static and constructor method and call each of them in a paramaterized way
package module1;

public class Assignment26 {
	static void add(int a, int b)
	{
		int sum = a+b;
		System.out.println("The sum of two numbers is :" + sum);
	}
	
	void sub(int a, int b)
	{
		int res=a-b;
		System.out.println("The difference of two numbers is :" + res);
	}
	
	Assignment26(int a)
	{
		System.out.println("I am being called");
	}
	
	public static void main(String[] args) {
		
		Assignment26 a2 = new Assignment26(500);
		a2.sub(30, 10);
		add(20,20);
	}

}
