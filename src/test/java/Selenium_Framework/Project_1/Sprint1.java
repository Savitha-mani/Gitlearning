package Selenium_Framework.Project_1;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Sprint1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(5));
		List<String> itemsToAdd= new ArrayList<>();
		itemsToAdd.add("ZARA COAT 3");
		itemsToAdd.add("ADIDAS ORIGINAL");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/client");
		WebElement Email=driver.findElement(By.id("userEmail"));
		Email.sendKeys("yaazhinijagan@gmail.com");
		WebElement password=driver.findElement(By.id("userPassword"));
		password.sendKeys("Savi@123");
		WebElement login=driver.findElement(By.id("login"));
		login.click();
		List<WebElement> products=driver.findElements(By.cssSelector("div.card-body"));
		for(WebElement product: products) {
			//productList.add(ele.getText());
			String productName=product.findElement(By.cssSelector("h5")).getText();
			//System.out.println(productName);
			if (itemsToAdd.contains(productName)) {
				List<WebElement> buttons = product.findElements(By.tagName("button"));
			    WebElement addToCartBtn = buttons.get(1);
		        addToCartBtn.click();
		        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[aria-label='Product Added To Cart']")));
		        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ngx-spinner-overlay")));
		        System.out.println("Added to cart: " + productName);
		    }
		}	
		WebElement cart=driver.findElement(By.cssSelector("button[routerlink*='/dashboard/cart']"));
		cart.click();
		List<WebElement> selectedProducts=driver.findElements(By.xpath("//div[contains(@class,'cart')]//ul//h3"));
		List<String> cartProductNames = new ArrayList<>();
		for(WebElement selectedProduct : selectedProducts) {
			cartProductNames.add(selectedProduct.getText());
		}
		Assert.assertTrue(cartProductNames.containsAll(itemsToAdd), "Not all products were added in cart");
		WebElement checkout=driver.findElement(By.xpath("//button[contains(text(),'Checkout')]"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);",checkout);
		checkout.click();
		//checkout from the cartsdsarwewrwewetwetwr
		
				
	}

}
