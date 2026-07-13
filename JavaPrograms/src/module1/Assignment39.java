//Write a program with same variable present locally and globally and try to access them both in main method
package module1;

public class Assignment39 {
	int a =100;
	
	public static void main(String[] args) {
		int a = 10;
		Assignment39 a1 = new Assignment39();
		int sum = a + a1.a;
		System.out.println("The sum of global instance variable and local variable with same name is :" + sum);
	}

}
