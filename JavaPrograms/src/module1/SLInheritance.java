// This program contains both parent and child class, if you want to write your child and parent class in a sigle file one of the class will not have the access specifiers
package module1;

class Parent
{
	static void add()
	{
		int a = 10;
		int b = 20;
		int c = 30;
		int sum = a + b + c;
		System.out.println("The sum of three numbers is :" +sum);
		System.out.println("This is a parent class method");
	}
}

public class SLInheritance extends Parent {

	static void sub()
	{
		int  a  = 10;
		int b = 20;
		int diff = a - b;
		System.out.println("The difference between two numbers are :" +diff);
		System.out.println("This is a child class method");
	}
	public static void main(String[] args) {
		add();
		sub();

	}

}
