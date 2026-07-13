//Write a program to call paramaterized constructor overloading
package module1;

public class Assignment28 {
	
	Assignment28(int a)
	{
		System.out.println("I am Paramaterized constructor1");
	}
	
	Assignment28(int a, int b)
	{
		System.out.println("I am Paramaterized constructor 2");
	}
	
	Assignment28(String s)
	{
		System.out.println("I am paramaterized constructor 3");
	}
	
	public static void main(String[] args) {
		new Assignment28(500);
		new Assignment28(100,500);
		new Assignment28("Manpreet");
	}

}
