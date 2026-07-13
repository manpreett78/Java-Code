//Write a program using different math class methods

package module1;

public class Assignment11 {
	public static void main(String[] args) {
		
		// addExact(int, int)
		
		int a = 10;
		int b = 20;
		int add1 = Math.addExact(a, b);
		System.out.println("The sum of two numbers is :" + add1);
		
		
		//addExact(long, long)
		long c = 5000000l;
		long d = 4000000l;
		long add2 = Math.addExact(c, d);
		System.out.println("The sum of numbers is :" + add2);
		
		
		//substractExact(int, int)
		int e = 50;
		int f = 40;
		int sub1 = Math.subtractExact(e, f);
		System.out.println("The substraction of two integer numbers are :" +sub1);
		
		
		//substractExact(long, long)
		long g = 5000000l;
		long h = 4000000l;
		long sub2 = Math.subtractExact(g, h);
		System.out.println("The substraction of two numbers is :" +sub2);
		
		
		//multiplyExact(int, int)
		
		int i = 20;
		int j = 5;
		int mult1 = Math.multiplyExact(i, j);
		System.out.println("The multiplication of two integers is :" +mult1);
		
		//multiplyExact(long, int)
		
		long k = 500000000000l;
		int l = 50;
		long mult2 = Math.multiplyExact(k, l);
		System.out.println("The multiplication of two numbers is :" +mult2);
		
		//multiplyExact(long, long)
		
		long m = 600000l;
		long n = 30l;
		long mult3 = Math.multiplyExact(m, n);
		System.out.println("The multiplication of two long numbers is :" +mult3);
		
		//min(int, int)
		
		int o = 20;
		int p = 5;
		int min1 = Math.min(o, p);
		System.out.println("The minimum of two numbers is :" +min1);
		
		//min(double, double)
		
		double q = 6.53245;
		double r = 15.333567;
		double min2 = Math.min(q, r);
		System.out.println("The minimum between two numbers is :" +min2);
		
		//min(float, float)
		
		float f1 = 15.25f;
		float f2 = 12.25f;
		float min3 = Math.min(f1, f2);
		System.out.println("The minimum between two float numbers is :" +min3);
		
		//min(long, long)
		
		long z1 = 500000000l;
		long z2 = 600000000l;
		long min4 = Math.min(z1, z2);
		System.out.println("The minimum between two long numbers is :" +min4);
		
		//max(double, double)
		double d1 = 15.55;
		double d2 = 35.78;
		double max1 = Math.max(d1, d2);
		System.out.println("The maximum between two double numbers is :" +max1);
		
		//max(float, float)
		float f3 = 15.6f;
		float f4 = 4.5f;
		float max2 = Math.max(f3, f4);
		System.out.println("The maximum between two float numbers is :" +max2);
		
		//max(long, long)
		long l3 = 4000000000l;
		long l4 = 20000000l;
		long max3 = Math.max(l3, l4);
		System.out.println("The maximum between two is :" +max3);
		
		//abs(int)
		
		int i1 = -900;
		int abs1 = Math.abs(i1);
		System.out.println("The absolute integer value is :" +abs1);
		
		//abs(double)
		double zz1 = 15.55565;
		double abs2 = Math.abs(zz1);
		System.out.println("The absolute double value is :" +abs2);
		
		//abs(float)
		float c1 = 21.223f;
		float abs3 = Math.abs(c1);
		System.out.println("The absolute float value is  :" +abs3);
		
		//abs(long)
		long e1 = -50000000055l;
		long abs4 = Math.abs(e1);
		System.out.println("The absolute long value is :" +abs4);
		
		//random()
		double random1 = Math.random();
		System.out.println("The random numbers generaterd are :" +random1);
}
}