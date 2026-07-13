// Write a Program to create a Non-Static Method and call it inside a main method

package module1;

public class Assignment12 {
	
	void add()
	{
		int a = 10;
		int b = 20;
		int sum = a+b;
		System.out.println("The addition of two numbers entered is :" +sum);
	}
	
	public static void main(String[] args) {
		System.out.println("This is a Main method");
		
		Assignment12 a1 = new Assignment12();
		a1.add();
	}

}
