package testdemoprestashop;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class HomwPage extends Base {
	
	
	@Test(priority=1)
	public void addToWishlistTest() {
		

	    driver.navigate().to("https://demo.prestashop.com/#/en/front");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	    // Wait for iframe and switch to it
	    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
	            By.cssSelector("iframe")));
    
	 // Locate the product tile (parent element)
	    WebElement productTile = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("(//img[@alt='Hummingbird printed t-shirt'])[1]")));

	    // Create Actions object
	    Actions actions = new Actions(driver);

	    // Hover over the product tile
	    actions.moveToElement(productTile).perform();
	    
	    WebElement wishlistButton1=driver.findElement(By.xpath("(//button[@class='wishlist-button-add'])[1]"));
	    wishlistButton1.click();
	    
	    WebElement sighnInCancelButton=driver.findElement(By.xpath("(//button[@data-dismiss='modal'])[7]"));
	    sighnInCancelButton.click();
	    
	    System.out.println("wish list working properly");
	    	
		
	}
	
	@Test(priority=2)
	public void productTileQuickView() {
		

	    driver.navigate().to("https://demo.prestashop.com/#/en/front");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	    // Wait for iframe and switch to it
	    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
	            By.cssSelector("iframe")));
    
	 // Locate the product tile (parent element)
	    WebElement productTile = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("(//img[@alt='Hummingbird printed t-shirt'])[1]")));

	    // Create Actions object
	    Actions actions = new Actions(driver);

	    // Hover over the product tile
	    actions.moveToElement(productTile).perform();

	    // Now wait for Quick View button to be clickable
	    WebElement quickView = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//a[@data-link-action='quickview'])[1]")));

	    // Click Quick View
	    quickView.click();
	    
	  //select size M from size dropdown
	    WebElement sizeOptionQV= driver.findElement(By.xpath("//select[@id='group_1']"));
	    Select selectorsizeOptionQV=new Select(sizeOptionQV);
	    selectorsizeOptionQV.selectByValue("2");
	    
	    //select colour black
	    WebElement colorOptionBlackQV=driver.findElement(By.xpath("//input[@title='Black']"));
	    colorOptionBlackQV.click();
	    
	    //select quantity 2
	    WebElement productQuantityQV=driver.findElement(By.xpath("//i[@class='material-icons touchspin-up']"));
	    productQuantityQV.click();
	    
	    WebElement addToCartButtonQV=driver.findElement(By.xpath("//button[@data-button-action='add-to-cart']"));
	    addToCartButtonQV.click();
	    
	    WebElement proceedToCheckoutButtonQV=driver.findElement(By.xpath("//a[text()='Proceed to checkout']"));
	    proceedToCheckoutButtonQV.click();
	    
	    System.out.println("PRODUCT ADDED TO CART USING QUICK VIEW OPTION.");
	    
	    
	}

}
