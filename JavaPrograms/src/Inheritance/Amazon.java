package Inheritance;

public class Amazon extends Object {
	Amazon()
	{
		this(100);
		System.out.println("Constructor1");
	}
	
	Amazon(int a)
	{
		this(10,10.6);
		System.out.println("Constructor2");
		
	}
	
	Amazon(int a, double b)
	{
		System.out.println("Constructor3");
	}
	
	public static void main(String[] args) {
		Amazon a1 = new Amazon();
		System.out.println(a1.getClass());
	}

}
