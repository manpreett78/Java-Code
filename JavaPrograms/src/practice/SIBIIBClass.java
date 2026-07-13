package practice;

public class SIBIIBClass {
	static
	{
		System.out.println("This is SIB");
	}
	{
		System.out.println("This is IIB1");
	}
	{
		System.out.println("This is IIB2");
	}
	SIBIIBClass()
	{
		System.out.println("Constructor 1");
	}
	SIBIIBClass(int a)
	{
		System.out.println("Constructor 2");
	}
	public static void main(String[] args) {
		System.out.println("This is Main Method");
		SIBIIBClass s1 = new SIBIIBClass();
		new SIBIIBClass(100);
	}

}
