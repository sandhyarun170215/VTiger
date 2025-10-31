package practice;

import org.testng.annotations.Ignore;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(genericUtility.ListenersImplimentation.class)
public class TestNGPractice {
	
	@Test
	public void display() 
	{
		System.out.println("hi");
	}
	
	@Test(priority=1,dependsOnMethods= {"modifyUser"})
	public void createUser()
	{
		System.out.println("user is created");
	}
	
	@Test(invocationCount=2)
	 public void modifyUser()
	 {
		 System.out.println("user is modified");
	 }
	
	//@Ignore
	@Test(priority=2)
	 public void deleteUser()
	 {
		 System.out.println("user is deleted");
	 }

}
