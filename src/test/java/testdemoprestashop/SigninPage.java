package testdemoprestashop;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class SigninPage extends Base {
	
	String email;
	String password="Advitha1212<3";
	
@Test(priority=1)
public void signInPageTest() {
		
		driver.navigate().to("https://demo.prestashop.com/#/en/front");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		
		// Wait for iframe and switch to it
	    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.cssSelector("iframe")));
	    
	    WebElement signInLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='_desktop_user_info']")));
	    //signInLink.click();
	    
	    Actions actions= new Actions(driver);
		actions.click(signInLink).perform();
	    
	    WebElement createAccountLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@data-link-action='display-register-form']")));
	    createAccountLink.click();
	    
	    
	    ////////////////////////////////////
	    ///CREATE ACCOUNT CA
	    
	    WebElement socialTitleMrsCA=driver.findElement(By.xpath("//input[@id='field-id_gender-2']"));
		 socialTitleMrsCA.click();
		 
		 WebElement firstNameCA=driver.findElement(By.xpath("//input[@id='field-firstname']"));
		 firstNameCA.sendKeys("AISWARYA");
		 
		 WebElement lastNameCA=driver.findElement(By.xpath("//input[@id='field-lastname']"));
		 lastNameCA.sendKeys("DHANANJAYAN");
		 
		 
		 email = generateEmail();
		 WebElement emailCA=driver.findElement(By.xpath("(//input[@id='field-email'])[1]"));
		 emailCA.sendKeys(email);
		 
		 WebElement passwordCA=driver.findElement(By.xpath("//input[@id='field-password']"));
		 passwordCA.sendKeys(password);
		 
		 WebElement dateOfBirthCA=driver.findElement(By.xpath("//input[@id='field-birthday']"));
		 dateOfBirthCA.sendKeys("02/02/2019");
		 
		 WebElement receiveOfferCheckBoxCA=driver.findElement(By.xpath("//input[@name='optin']"));
		 receiveOfferCheckBoxCA.click();
		 
		 WebElement termsAndConditionsCheckBoxCA=driver.findElement(By.xpath("//input[@name='psgdpr']"));
		 termsAndConditionsCheckBoxCA.click();
		 
		 
		 WebElement newsLetterCheckBoxCOG=driver.findElement(By.xpath("//input[@name='newsletter']"));
		 newsLetterCheckBoxCOG.click();
		 
		 WebElement customerPrivacyCheckBoxCOG=driver.findElement(By.xpath("//input[@name='customer_privacy']"));
		 customerPrivacyCheckBoxCOG.click();
		 
		 WebElement saveButtonCA=driver.findElement(By.xpath("//button[@data-link-action='save-customer']"));
		 saveButtonCA.click();
		 
		 System.out.println("Account created succsesfully....");
		 		 
	    		
	}

	@Test(priority=2,dependsOnMethods="signInPageTest()")
	public void signOutTest() {
		
			
			WebElement signOutLink=driver.findElement(By.xpath("(//a[contains(@href,'.demo.prestashop.com/?mylogout=')])[1]"));
			signOutLink.click();
			
			 System.out.println("Account sign out succsesfull...");
	}
	
	@Test(priority=3,dependsOnMethods="signOutTest()")
	public void logInTest() {
			
			driver.navigate().to("https://demo.prestashop.com/#/en/front");
		
	    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		
			// Wait for iframe and switch to it
	    	wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.cssSelector("iframe")));
	    
	    	WebElement signInLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='_desktop_user_info']")));
	    	//signInLink.click();
	    
	    	Actions actions= new Actions(driver);
	    	actions.click(signInLink).perform();			

			WebElement emailLI=driver.findElement(By.xpath("//input[@id='field-email']"));
			emailLI.sendKeys(email);
			
			WebElement passwordLI=driver.findElement(By.xpath("//input[@id='field-password']"));
			passwordLI.sendKeys(password);
			
			WebElement submitLoginButtonLI=driver.findElement(By.xpath("//button[@id='submit-login']"));
			submitLoginButtonLI.click();
			
			System.out.println("Account log in succsesfull...");

			
	}
	
	

}
