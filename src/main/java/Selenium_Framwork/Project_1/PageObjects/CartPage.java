package Selenium_Framwork.Project_1.PageObjects;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Selenium_Framework.Project_1.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent {
	WebDriver driver;
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//div[contains(@class,'cart')]//ul//h3")
	List<WebElement> selectedProducts;
	@FindBy(xpath="//button[contains(text(),'Checkout')]")
	WebElement checkout;
	
	public List<String> cartItems() {
		List<String> cartProductNames = new ArrayList<>();
		for(WebElement selectedProduct : selectedProducts) {
			cartProductNames.add(selectedProduct.getText());
		}
		return cartProductNames;
	}
	
	public void checkout() {
		scrollUntilVisible(checkout);
		checkout.click();
	}
	

}
