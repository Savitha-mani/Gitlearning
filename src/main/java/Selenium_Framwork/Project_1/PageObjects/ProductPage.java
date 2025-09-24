package Selenium_Framwork.Project_1.PageObjects;

import java.util.List;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Selenium_Framework.Project_1.AbstractComponents.AbstractComponent;

public class ProductPage extends AbstractComponent {
	Logger log = Logger.getLogger(ProductPage.class);
	WebDriver driver;
	@FindBy(css="div.card-body")
	List<WebElement> products;
	@FindBy(css="button[routerlink*='/dashboard/cart']")
	WebElement cart;
	By pdct=By.cssSelector("h5");
	By button=By.tagName("button");
	By productAddedMessage=By.cssSelector("div[aria-label='Product Added To Cart']");
	By spinner=By.cssSelector(".ngx-spinner-overlay");
	public ProductPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	public List<WebElement> getproductList() {	
		log.info("Products listed" + products);
			return products;
}
	public void getProductName(List<String> itemsToAdd) {
		for(WebElement product: getproductList()) {
			//productList.add(ele.getText());
			String productName=product.findElement(pdct).getText();
			log.info("The added Products"+productName);
			if (itemsToAdd.contains(productName)) {
				List<WebElement> buttons = product.findElements(button);
				log.info("Click Cart button");
			    WebElement addToCartBtn = buttons.get(1);
		        addToCartBtn.click();
		        //wait.until(ExpectedConditions.visibilityOfElementLocated(productAddedMessage));
		        waitForElementToVisible(productAddedMessage);
		        waitForElementToInVisible(spinner);
		        log.info("Added to cart: " + productName);
		    }
		}	
	}
	
	public void gotoCart() {
		cart.click();
	}
	
	
}
