package testdemoprestashop;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class Base {
	
	WebDriver driver;
	@Parameters("browser")
	@BeforeClass
	public void initilizeBrowser(String browser)
	{
	
        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } 
        else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } 
        else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } 
        else {
            System.out.println("Invalid Browser");
        }
		
		
		driver.get("https://demo.prestashop.com/#/en/front");
	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
	
		driver.manage().window().maximize();
	}
	
	public static String generateEmail() {
	    return "testuser" + System.currentTimeMillis() + "@gmail.com";
	}
	
	
	@AfterClass
	public void browserQuit()
	{
		driver.quit();
		//driver.close();
	}
	

}
