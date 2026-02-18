package pagepackage;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TextExtract {
	
	ChromeDriver driver;
	
	@FindBy(xpath="//a[@data-testid=\"open-registration-form-button\"]")
	WebElement createButton;
	
	@FindBy(xpath="/html/body/div[1]/div/div/div[2]/div/div/div")
	WebElement buttonText;
	
	@FindBy(xpath="//button[@name=\"websubmit\"]")
	WebElement sigupButton;
	
	
	public TextExtract(ChromeDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void clickCreateButton() 
	{
		createButton.click();
	}
	
	public void textDisplay() 
	{
		String expectedText = "Create a new account";
		String getbuttonText = buttonText.getText();
		
		if (expectedText.equals(getbuttonText)) 
		{
			System.out.println(expectedText);
		}
		else 
		{
			System.out.println("does not match");
		}
	}
		
	public void clickSignupButton() 
	{
		sigupButton.click();
	}

	}

	


