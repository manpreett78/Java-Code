package module2;

public class SubClass1 extends SupClass {
	
	void div()
	{
		int a = 10;
		int b = 2;
		int division = a / b;
		System.out.println("The division of two numbers is :" +division);
	}

	public static void main(String[] args) {
		SubClass1 s1 = new SubClass1();
		s1.div();
		s1.add();
		s1.sub();
	}
}
