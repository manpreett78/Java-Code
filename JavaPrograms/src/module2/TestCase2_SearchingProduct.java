package module2;
import module1.Screenshotlogic;

public class TestCase2_SearchingProduct extends LoginCode1 {
	
	static void searchingProduct()
	{
		System.out.println("Searching Product");
	}

	public static void main(String[] args) {
		
		loginWithValidCredentials();
		searchingProduct();
		logout();
		callMeWhenTestCasesFail();
		TestCase2_SearchingProduct s1 = new TestCase2_SearchingProduct();
		s1.CallMe();

	}

}
