//Write A Program on This Keyword
package module1;

public class Assignment120 {
	
	int a =10;
	
	int b =20;
	
	int sum(int a, int b)
	{
		this.a = a;
		this.b = b;
		int res = this.a +this.b;
		return res;
	}
	
	public static void main(String[] args) {
		Assignment120 a1 = new Assignment120();
		System.out.println(a1.sum(300, 400));
	}

}
