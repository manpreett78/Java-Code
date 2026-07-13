//write a program to call combination of static and non static non parameterized method overloading
package module1;

public class Assignment23 {
	static void add(int a, int b)
	{
		int sum = a+b;
		System.out.println("The sum of two integer numbers is :" + sum);
	}
	
	void add()
	{
		int a = 20;
		int b= 30;
		int sum1 = a+ b;
		System.out.println("The sum of two numbers is :" + sum1);
	}
	
	public static void main(String[] args) {
		add(100,300);
		Assignment23 a1 = new Assignment23();
		a1.add();
	}

}
