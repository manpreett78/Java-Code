//Write a program to call a parameterized static method present inside your own class
package module1;

public class Assignment16 {
	
	static void avg(int a, int b, int c)
	{
		int sum = a+b+c;
		int avg1 = sum/3;
		System.out.println("The average of three integer numbers is :" +avg1);
	}

	public static void main(String[] args) {
		
		avg(20,30,40);
		
	}
}
