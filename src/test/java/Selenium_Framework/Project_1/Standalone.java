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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import static org.openqa.selenium.support.locators.RelativeLocator.with;
import org.testng.Assert;

public class Standalone {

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
		WebElement creditcard=driver.findElement(By.xpath("//div[text()='Credit Card Number ']"));
		WebElement creditcardnumber=driver.findElement(with(By.tagName("input")).below(creditcard));
		creditcardnumber.clear();
		creditcardnumber.sendKeys("1234567890");
		WebElement month= driver.findElement(By.xpath("//select[position()=1]"));
		Select select= new Select(month);
		select.selectByVisibleText("06");
		WebElement date=driver.findElement(By.xpath("//select[position()=2]"));
		Select select1= new Select(date);
		select1.selectByVisibleText("14");
		WebElement cvv=driver.findElement(By.xpath("//div[contains(text(),'CVV Code')]"));
		WebElement cvvcode=driver.findElement(with(By.tagName("input")).below(cvv));
		cvvcode.sendKeys("133");
		WebElement selectcountry=driver.findElement(By.cssSelector("input[placeholder*='Select Country']"));
		selectcountry.sendKeys("India");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		List<WebElement>countries=driver.findElements(By.xpath("//section[@class='ta-results list-group ng-star-inserted']//button//span"));
		for(WebElement country :countries) {
			
			if(country.getText().trim().equalsIgnoreCase("India")) {
			System.out.println(country.getText().trim());
			wait.until(ExpectedConditions.elementToBeClickable(country));
			country.click();
			break;
			}
		}
		
		//wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ta-backdrop")));
		WebElement Placeorder=driver.findElement(By.xpath("//a[normalize-space()='Place Order']"));
		Placeorder.click();
		List<WebElement> orderids=driver.findElements(By.xpath("//tr[@class='ng-star-inserted']"));
		List<String> orderidList=new ArrayList<>();
		for(WebElement orderid: orderids) {
			orderidList.add(orderid.getText());
		}
		System.out.println(orderidList);
		
		
				
	}

}
