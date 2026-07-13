//Write a program to call a parameterized non static method present outside your own class
package module1;

public class Assignment19 {
	public static void main(String[] args) {
		System.out.println("This is a main method");
		Assignment18 a2 = new Assignment18();
		a2.avg(500, 500, 500);
	}

}
