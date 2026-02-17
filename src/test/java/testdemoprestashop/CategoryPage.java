package testdemoprestashop;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class CategoryPage extends Base
{
	
	
	@Test(priority=1)
	public void testsubCategorySelect() 
	{
		

	    driver.navigate().to("https://demo.prestashop.com/#/en/front");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	    // Wait for iframe and switch to it
	    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
	            By.cssSelector("iframe")));

	    
	    //click product tile from homepage
	    WebElement clothesCategoryLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@href,'.demo.prestashop.com/3-clothes')]")));
	    clothesCategoryLink.click();
	    
	    
	    WebElement subCategoryMen=driver.findElement(By.xpath("//img[@alt='Men']"));
	    
	  
	    
	    Actions actions = new Actions(driver);
	    actions.moveToElement(subCategoryMen).perform();
	    actions.click(subCategoryMen).perform();
	    
	    
		        
	   }
	
	
	

	@Test(priority=2)
	public void testreleveancedropdown() 
	{
		

	    driver.navigate().to("https://demo.prestashop.com/#/en/front");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	    // Wait for iframe and switch to it
	    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
	            By.cssSelector("iframe")));

	    
	    //click product tile from homepage
	    WebElement clothesCategoryLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@href,'.demo.prestashop.com/3-clothes')]")));
	    clothesCategoryLink.click();
	    
		WebElement relevance= driver.findElement(By.xpath("//button[@class='btn-unstyle select-title']"));
		relevance.click();
		
		WebElement relevanceoptionAtoZ= driver.findElement(By.xpath("//a[contains(@href,'.demo.prestashop.com/3-clothes?order=product.name.asc')]"));
		relevanceoptionAtoZ.click();
		
		        
	   }
	
	
}

