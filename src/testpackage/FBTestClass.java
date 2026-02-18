package testpackage;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import basepackage.FBBaseClass;
import pagepackage.FBloginpage;
import pagepackage.TextExtract;


public class FBTestClass extends FBBaseClass {
	
	@AfterTest
//	public void testFBLogin() 
//	{
//		FBloginpage obj1=new FBloginpage(driver);
//		obj1.setValues("akhila@gmail.com", "akh1234*");
//		obj1.login();
//	}
//	
	
	public void clickCreateButtonTest() 
	{
	    TextExtract obj2 = new TextExtract(driver);
	    obj2.clickCreateButton();
	    obj2.textDisplay();
	    obj2.clickSignupButton();
	}
	
	
}
	

	
	
	
	
		
		
	


