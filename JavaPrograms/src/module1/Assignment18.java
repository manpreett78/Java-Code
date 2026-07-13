//Write a program to call a parameterized non static method present inside your own class
package module1;

public class Assignment18 {
	
	void avg(int a, int b, int c)
	{
		int sum = a+b+c;
		int avg1 = sum/3;
		System.out.println("The average of three numbers is :" + avg1);
	}
	
	public static void main(String[] args) {
		System.out.println("This is a main method");
		Assignment18 a1 = new Assignment18();
		a1.avg(100, 200, 300);
	}

}
