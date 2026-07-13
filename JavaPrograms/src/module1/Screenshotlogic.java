package module1;

public class Screenshotlogic {
	public static void callMeWhenTestCasesPass()
	{
		System.out.println("Store it in Pass Folder");
	}
	
	public static void callMeWhenTestCasesFail()
	{
		System.out.println("Store it in Fail folder");
	}

	public void CallMe()
	{
		System.out.println("This is a non static method in the parent class in Package 1");
	}
}
