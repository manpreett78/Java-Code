//Write a program to declare a variable inside a static and non static method for local variable
package module1;



public class Assignment34 {
	
	static void add()
	{
		int a = 100;
		int b = 200;
		int sum = a+b;
		System.out.println("The sum of two numbers is :" + sum);
	}

	void div()
	{
		int a = 50;
		int b = 5;
		int res = a/b;
		System.out.println("The result of divison is :" + res);
	}
	public static void main(String[] args) {
		Assignment34 a1 = new Assignment34();
		a1.div();
		add();
	}
}
