package Inheritance;

public class MethodOverride extends ParentClass {
	void login()
	{
		super.login();
		System.out.println("Login with emailid");
	}
	public static void main(String[] args) {
		MethodOverride m3 = new MethodOverride();
		m3.login();
	}
}
