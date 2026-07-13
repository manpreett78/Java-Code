package module2;

public class SubClass2 extends SupClass {
	
	static void multiply()
	{
		int a = 10;
		int b = 20;
		int mult = a * b;
		System.out.println("The multiplication of two numbers is :" +mult);
	}

	void modulas()
	{
		int a = 10;
		int b = 3;
		int mod = a % b;
		System.out.println("The remainder of the division of two numbers is :" +mod);
	}
	public static void main(String[] args) {
		multiply();
		SubClass2 s2 = new SubClass2();
		s2.add();
		s2.sub();
		s2.modulas();
	}
}
