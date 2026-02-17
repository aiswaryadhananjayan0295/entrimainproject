package testdemoprestashop;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DemoAddToCartAndCheckOut extends Base {
	
	
	@Test(priority=1)
	public void testHomepageLoad() {
		
	    // Verify page title, header, main content visible
		String expectedTitle="PrestaShop Live Demo";
	    String actualTitle = driver.getTitle();    
		//to check if the title matches 
		Assert.assertEquals(actualTitle, expectedTitle, "Homepage title mismatch");
		System.out.println("Homepage loaded successfully: " + actualTitle);
		
	}
	@Test(priority=2)
	public void addProductToCart() {
		//driver.navigate().to(("https://demo.prestashop.com/#/en/front"));
		
	

		    driver.navigate().to("https://demo.prestashop.com/#/en/front");

		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		    // Wait for iframe and switch to it
		    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
		            By.cssSelector("iframe")));

		    
		    //click product tile from homepage
		    WebElement hummingbirdPrintedTshirtTile = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//img[@alt='Hummingbird printed t-shirt'])[1]")));
		    hummingbirdPrintedTshirtTile.click();
		    
		    ////product page
		    
		    //select size M from size dropdown
		    WebElement sizeOption= driver.findElement(By.xpath("//select[@id='group_1']"));
		    Select selectorsizeOption=new Select(sizeOption);
		    selectorsizeOption.selectByValue("2");
		    
		    //select colour black
		    WebElement colorOptionBlack=driver.findElement(By.xpath("//input[@title='Black']"));
		    colorOptionBlack.click();
		    
		    //select quantity 2
		    WebElement productQuantity=driver.findElement(By.xpath("//i[@class='material-icons touchspin-up']"));
		    productQuantity.click();
		    
		    WebElement addToCartButton=driver.findElement(By.xpath("//button[@data-button-action='add-to-cart']"));
		    addToCartButton.click();
		    
		    WebElement proceedToCheckoutButton=driver.findElement(By.xpath("//a[text()='Proceed to checkout']"));
		    proceedToCheckoutButton.click();
		    
		    
		    //cart page 
		    //click proceed to checkout
		    
			WebElement proceedToCheckoutButtonCart = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@href, '.prestashop.com/order')]")));
			proceedToCheckoutButtonCart.click();

		    			
	}
	
	
	
	@Test(priority=3,dependsOnMethods="addProductToCart()")
	public void checkoutPage() {
		

		    //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			/////////////////////////////////////////////////////////////////////////////////////////////////////////
			//checkout page [CHECKOUT PAGE GUEST COG]
			
			
			WebElement orderAsGuestLinkCOG=driver.findElement(By.xpath("//a[contains(@href,'#checkout-guest-form')]"));
			orderAsGuestLinkCOG.click();
			
			 WebElement socialTitleMrsCOG=driver.findElement(By.xpath("//input[@id='field-id_gender-2']"));
			 socialTitleMrsCOG.click();
			 
			 WebElement firstNameCOG=driver.findElement(By.xpath("//input[@id='field-firstname']"));
			 firstNameCOG.sendKeys("AISWARYA");
			 
			 WebElement lastNameCOG=driver.findElement(By.xpath("//input[@id='field-lastname']"));
			 lastNameCOG.sendKeys("DHANANJAYAN");
			 
			 WebElement emailCOG=driver.findElement(By.xpath("(//input[@id='field-email'])[1]"));
			 emailCOG.sendKeys("aiswarya@gmail.com");
			 
			 WebElement dateOfBirthCOG=driver.findElement(By.xpath("//input[@id='field-birthday']"));
			 dateOfBirthCOG.sendKeys("02/02/2019");
			 
			 WebElement receiveOfferCheckBoxCOG=driver.findElement(By.xpath("//input[@name='optin']"));
			 receiveOfferCheckBoxCOG.click();
			 
			 WebElement termsAndConditionsCheckBoxCOG=driver.findElement(By.xpath("//input[@name='psgdpr']"));
			 termsAndConditionsCheckBoxCOG.click();
			 
			 WebElement newsLetterCheckBoxCOG=driver.findElement(By.xpath("//input[@name='newsletter']"));
			 newsLetterCheckBoxCOG.click();
			 
			 WebElement customerPrivacyCheckBoxCOG=driver.findElement(By.xpath("//input[@name='customer_privacy']"));
			 customerPrivacyCheckBoxCOG.click();
			 
			 WebElement continueButtonGuestDetailsCOG=driver.findElement(By.xpath("(//button[@name='continue'] )[1]"));
			 continueButtonGuestDetailsCOG.click();
			 
			 WebElement companyCOG=driver.findElement(By.xpath("//input[@id='field-company']"));
			 companyCOG.sendKeys("entri");
			 
			 WebElement address1COG=driver.findElement(By.xpath("//input[@id='field-address1']"));
			 address1COG.sendKeys("entri house ,thrissur");
			 
			 WebElement address2COG=driver.findElement(By.xpath("//input[@id='field-address2']"));
			 address2COG.sendKeys("entri house2 ,thrissur");
			 
			 WebElement cityCOG=driver.findElement(By.xpath("//input[@id='field-city']"));
			 cityCOG.sendKeys("thrissur");
			 
			
			WebElement selectStateCOG= driver.findElement(By.xpath("//select[@id='field-id_state']"));
			Select selecterselectStateCOG=new Select(selectStateCOG);
			selecterselectStateCOG.selectByValue("13");
			
			
			WebElement postCodeCOG=driver.findElement(By.xpath("//input[@id='field-postcode']"));
			postCodeCOG.sendKeys("12345");
			
			//select[@id='field-id_country']
			
			WebElement selectCountryCOG= driver.findElement(By.xpath("//select[@id='field-id_country']"));
			Select selecterselectCountryCOG=new Select(selectCountryCOG);
			selecterselectCountryCOG.selectByValue("21");
			
			WebElement addressConfirmButtonCOG=driver.findElement(By.xpath("//button[@name='confirm-addresses']"));
			addressConfirmButtonCOG.click();
			
			WebElement deliveryMessageCOG=driver.findElement(By.xpath("//textarea[@id='delivery_message']"));
			deliveryMessageCOG.sendKeys("this is a gift");
			
			
			WebElement confirmDeliveryOptionButtonCOG=driver.findElement(By.xpath("//button[@name='confirmDeliveryOption']"));
			confirmDeliveryOptionButtonCOG.click();
			
			
			WebElement tCagreeCheckBoxCOG=driver.findElement(By.xpath("//input[contains(@id,'conditions_to_approve')]"));
			tCagreeCheckBoxCOG.click();
			
			System.out.println("add to cart and checkout flow is succsesfull. Place Order Button is always disabled because its an demo site ");	
			////////////////////////////////////////////////////////////////////////////////
	}
		    
		    
	

}
