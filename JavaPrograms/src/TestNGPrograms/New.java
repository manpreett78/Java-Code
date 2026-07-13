package TestNGPrograms;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class New {
	@Test
	public void test()
	{
		System.out.println("This is a test");
	}
	
	@AfterMethod
	public void am()
	{
		System.out.println("This is After Method");
	}
	
	@AfterClass
	public void ac()
	{
		System.out.println("This is After Class");
	}
	
	@AfterTest
	public void at()
	{
		System.out.println("This is After test");
	}
	
	@AfterSuite
	public void as()
	{
		System.out.println("This is After suite");
	}
	
	@BeforeTest
	public void bt()
	{
		System.out.println("This is before test");
	}
	
	@BeforeClass
	public void bc()
	{
		System.out.println("This is before class");
	}
	
	@BeforeMethod
	public void bm()
	{
		System.out.println("This is before Method");
	}
	
	@BeforeSuite
	public void bs()
	{
		System.out.println("This is before suite");
	}
}
