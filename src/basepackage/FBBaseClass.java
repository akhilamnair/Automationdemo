package basepackage;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

public class FBBaseClass {
	
	public static ChromeDriver driver;
	
	 @BeforeTest
	 public void setUp() 
	 {
		 driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.facebook.com/");	 
	 }

}
