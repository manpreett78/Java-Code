//Write a program to call non paramaterized Constructor overloading
package module1;

public class Assignment27 {
	 
	Assignment27()
	{
		System.out.println("Non Paramaterized Constructor");
	}
	
	Assignment27(String s)
	{
		System.out.println("paramaterized constructor");
	}

	public static void main(String[] args) {
		new Assignment27();
		new Assignment27("Manpreet");
	}
}
