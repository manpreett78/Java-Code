//Write a Program to create 3 non parameterized non static method and try calling them inside main method
package module1;

public class Assignment13 {

	void add()
	{
		int a = 200;
		int b = 40;
		int sum = a+b;
		System.out.println("The sum of two numbers is :" +sum);
	}
	
	void sub()
	{
		float f = 15.75f;
		float g = 12.24f;
		float res = f - g;
		System.out.println("The substraction of two numbers is :" +res);
	}
	
	void multiply()
	{
		double d1 = 20.55;
		double d2 = 4.55;
		double mul = d1*d2;
		System.out.println("Multiplication of two numbers is :" +mul);
	}
	
	public static void main(String[] args) {
		System.out.println("This is a main method");
		Assignment13 a3 = new Assignment13();
		a3.add();
		Assignment13 a4 = new Assignment13();
		a4.sub();
		Assignment13 a5 = new Assignment13();
		a5.multiply();
		
	}
}
