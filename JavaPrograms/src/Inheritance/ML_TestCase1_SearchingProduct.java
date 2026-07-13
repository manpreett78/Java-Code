package Inheritance;

public class ML_TestCase1_SearchingProduct extends ML_LoginCode {
	static void searchingProduct()
	{
		System.out.println("Searching Product:");
	}
	public static void main(String[] args) {
		loginWithValidCredentials();
		searchingProduct();
		logout();
		callMeWhenTestCasesPass();
	}
}
