//Write a program to call combination of static and nonstatic parameterized method overloading
package module1;

public class Assignment22 {
	
	static void avg(int a, int b)
	{
		int sum = a+b;
		int avg1 = sum/2;
		System.out.println("The average of two integer numbers is :" + avg1);
	}
	
	static void avg(int a, int b, int c)
	{
		int sum1 = a+b+c;
		int avg2 = sum1/3;
		System.out.println("The average of three integer numbers is :" + avg2);
	}
	
	void avg(double a, double b)
	{
		double sum2 = a+b;
		double avg3 = sum2/2;
		System.out.println("The average of two double numbers is :" +avg3);
	}
	
	void avg(long a, long b, long c)
	{
		long sum3 = a+b+c;
		long avg4 = sum3/3;
		System.out.println("The average of three long numbers is :" + avg4);
	}

	public static void main(String[] args) {
		avg(20,30);
		avg(15,25,35);
		Assignment22 a1 = new Assignment22();
		a1.avg(15.5, 25.5);
		a1.avg(50000l, 400000l, 60000000l);
		
	}
}
