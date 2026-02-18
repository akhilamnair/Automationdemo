package pagepackage;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FBloginpage {
	
	ChromeDriver driver;
	
	@FindBy(id="email")
	WebElement userName;
	
	@FindBy(id="pass")
	WebElement passWord;
	
	@FindBy(name="login")
	WebElement loginButton;
	
	
	public FBloginpage(ChromeDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public void setValues(String username,String password) 
	{
		userName.sendKeys(username);
		passWord.sendKeys(password);
	}
	
	public void login() 
	{
		loginButton.click();
	}
	
	
	
	
	


}
