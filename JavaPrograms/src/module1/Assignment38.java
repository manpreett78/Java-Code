//Write a program to update static and non static global variables
package module1;

public class Assignment38 {
	
	static int a = 100;
	int b = 200;
	
	static void add()
	{
		a = 200;
		System.out.println("The value of the static global variable after updation is :" + a);
		Assignment38 a1 = new Assignment38();
		a1.b = 400;
		System.out.println("The value of the global instance variable after updation is :" + a1.b);
		int sum = a+ a1.b;
		System.out.println("The sum of two updated global variables is :" +sum);
	}
	
	public static void main(String[] args) {
		System.out.println(a);
		Assignment38 a2 = new Assignment38();
		System.out.println(a2.b);
		add();
	}

}
