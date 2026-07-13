package TestNGPrograms;

import org.testng.annotations.Test;

public class priorityClass {
	
	@Test(priority=2, invocationCount=2)
	public void login()
	{
		
	}

	
	@Test(priority=1)
	public void registration()
	{
		
	}
	
	@Test(priority=3)
	public void logout()
	{
		
	}
}
