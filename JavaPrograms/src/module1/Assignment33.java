//Write a program to declare a global variable
package module1;

public class Assignment33 {
	static int a = 10;
	int b = 20;
	
	void avg()
	{
		int c = 30;
		int sum = a+b+c;
		int avg = sum/3;
		System.out.println("The average of three numbers is :" + avg);
	}
public static void main(String[] args) {
	Assignment33 a1 = new Assignment33();
	a1.avg();
	System.out.println(a1.b);
	System.out.println(a);
}
}
