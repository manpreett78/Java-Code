package Inheritance;

class N2
{
	static void add()
	{
		System.out.println("Parent class methods");
	}
}

public class N1 extends N2
{
	static void sub()
	{
		System.out.println("Child class Methods:");
	}
	public static void main(String[] args) 
	{
		add();
		sub();
	}
}
