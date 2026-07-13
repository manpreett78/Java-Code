//Write a program to declare a variable inside a static method, inside a non static method and as a global variable
package module1;

public class Assignment35 {
	 int a=200;
	
	static void add()
	{
		int b = 100;
		Assignment35 a1 = new Assignment35();
		int sum = a1.a+b;
		System.out.println("The sum of two numbers which include a gobal variable and local variable is :" + sum);
		
	}
	
	void sub()
	{
		int b = 200;
		int res = a -b;
		System.out.println("The difference between two numbers is :" + res);
	}
	
	public static void main(String[] args) {
		add();
		Assignment35 a1 = new Assignment35();
		System.out.println("The global variable is :" + a1.a);
		a1.sub();
		
	}

}
