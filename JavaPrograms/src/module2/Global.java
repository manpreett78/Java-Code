package module2;

public class Global {
	static int a = 15;
	int b = 10;
	
	static void add()
	{
		Global g1 = new Global();
		int sum = a + g1.b;
		System.out.println("The sum of two numbers is:" + sum);
	}

	void sub()
	{
		//Global g2 = new Global ();
		int diff = a - b;
		System.out.println("The difference between two number is :" + diff);
	}
	
	public static void main(String[] args) {
		add();
		Global g3 = new Global();
		g3.sub();
	}
}
