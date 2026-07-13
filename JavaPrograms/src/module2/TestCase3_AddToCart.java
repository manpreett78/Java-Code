package module2;

public class TestCase3_AddToCart extends LoginCode1 {
	
	static void addToCart()
	{
		System.out.println("Adding to cart");
	}

public static void main(String[] args) {
	loginWithValidCredentials();
	addToCart();
	logout();
	callMeWhenTestCasesPass();
}
}
