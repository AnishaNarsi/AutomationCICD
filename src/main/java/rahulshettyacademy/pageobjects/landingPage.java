package rahulshettyacademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstarctComponents.abstarctComponents;

public class landingPage extends abstarctComponents{
	
	WebDriver driver;
	public landingPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		
		PageFactory.initElements(driver, this);
	}

	
	//WebElement useremail = driver.findElement(By.id("userEmail"));
	
	@FindBy(id = "userEmail")
	WebElement useremail;
	
	@FindBy(id = "userPassword")
	WebElement passwordelement;
	
	@FindBy(id = "login")
	WebElement submit;
	
	public void loginApplication(String username, String password)
	{
		useremail.sendKeys(username);
		passwordelement.sendKeys(password);
		submit.click();
	}
	
	public void goTo()
	{
		driver.get("https://rahulshettyacademy.com/client");

	}
	
	

}
