//Write a program to call a static non parameterized method inside main method
package module1;

public class Assignment3 
{
	static void add()
	{
		int a = 10;
		int b = 20;
		int sum = a + b;
		System.out.println("The sum of two numbers are:" +sum);
	}
	public static void main(String[] args) 
	{
		System.out.println("This is a main Method");
		add();
	}
}
