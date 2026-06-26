package TestNG;

import org.testng.annotations.Test;

//1) Open APP
//2) Login	
//3) LogOut


public class FirstTestCase 
{
	@Test(priority=1)
	void openapp()
	{
		System.out.println("Open the Application...");
	}
	
	@Test(priority=2)
	void login()
	{
		System.out.println("Login to Application...");
	}
	
	@Test(priority=3)
	void logout()
	{
		System.out.println("Logout from Application...");
	}
	
}
