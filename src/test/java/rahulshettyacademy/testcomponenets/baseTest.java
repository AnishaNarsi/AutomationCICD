package rahulshettyacademy.testcomponenets;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.pageobjects.landingPage;



public class baseTest {
	
	
	public WebDriver driver;
	
	public WebDriver initialiseDriver() throws IOException
	{
	
	Properties prop = new Properties();
	FileInputStream fis = new FileInputStream("C:\\Users\\narsi\\SeleniumFrameworkDesign\\src\\main\\java\\rahulshettyacademy\\resources\\GobalData.properties");
	prop.load(fis);
	String browserName = prop.getProperty("browser");
	
	if (browserName.equalsIgnoreCase("chrome"))
	{
	WebDriverManager.chromedriver().setup();
	 driver = new ChromeDriver();
	
	
	}
	
	else if(browserName.equalsIgnoreCase("FireFox"))
	{
		System.out.println("FireFox Code");
	}
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().window().maximize();
	
	return driver;
}
	
	public void launchApplicaion() throws IOException
	{
		driver = initialiseDriver();
		landingPage landingpage = new landingPage(driver);
		landingpage.goTo();
	}
	
	
}

