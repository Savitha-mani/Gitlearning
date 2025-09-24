package Selenium_Framework.Project_1;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import Selenium_Framwork.Project_1.PageObjects.CartPage;
import Selenium_Framwork.Project_1.PageObjects.LandingPage;
import Selenium_Framwork.Project_1.PageObjects.OrderConfirmationPage;
import Selenium_Framwork.Project_1.PageObjects.PlaceOrderPage;
import Selenium_Framwork.Project_1.PageObjects.ProductPage;

public class Sprint1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Logger log = Logger.getLogger(Sprint1.class);
		List<String> itemsToAdd= new ArrayList<>();
		itemsToAdd.add("ZARA COAT 3");
		itemsToAdd.add("ADIDAS ORIGINAL");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		LandingPage landingpage=new LandingPage(driver);
		log.info("Going to Url");
		landingpage.gotoUrl();
		log.info("Going to LoginMethod");
		landingpage.Login();
		ProductPage productpage=new ProductPage(driver);
		productpage.getProductName(itemsToAdd);
		log.info("Going to gotoCart");
		productpage.gotoCart();
		CartPage cartpage=new CartPage(driver);
		log.info("Checking the cartproducts against the selected products");
		Assert.assertTrue(cartpage.cartItems().containsAll(itemsToAdd), "Not all products were added in cart");
		cartpage.checkout();
		PlaceOrderPage placeOrderPage=new PlaceOrderPage(driver);
		placeOrderPage.userInfo("1234567890", "06", "14", "133", "India");
		placeOrderPage.placeorder();
		OrderConfirmationPage orderConfirmationPage=new OrderConfirmationPage(driver);
		System.out.println(orderConfirmationPage.getOrderids());		
	}

}
