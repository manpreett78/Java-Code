package Inheritance;

public class TestCase1_SearchingProduct extends LoginCode
{
	static void searchingProduct()
	{
		System.out.println("Searching Product");
		
	}
	public static void main(String[] args) {
		loginWithValidCredentials();
		searchingProduct();
		logout();
	}
}
