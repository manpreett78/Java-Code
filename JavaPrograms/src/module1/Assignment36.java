//Write a program on Final Variable
package module1;

public class Assignment36 {

	static int a = 200;
	int b = 100;
	
	static void add()
	{
		Assignment36 a1 = new Assignment36();
		int sum = a + a1.b;
		System.out.println("The sum of two global variable is :" + sum);
	}
	
	void mul()
	{
		int mult = a * b;
		System.out.println("The multiplication of two numbers is :" + mult);
	}
	public static void main(String[] args) {
		System.out.println("The global static varible is :" + a);
		Assignment36 a1 = new Assignment36();
		System.out.println("The global instance variable is :" + a1.b);
		add();
		a1.mul();
	}
}
