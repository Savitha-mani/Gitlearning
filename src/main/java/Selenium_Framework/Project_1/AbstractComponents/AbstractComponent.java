package Selenium_Framework.Project_1.AbstractComponents;
//pagefactory
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstractComponent {
	WebDriver driver;
	WebDriverWait wait;
	public AbstractComponent(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		this.wait= new WebDriverWait(driver, Duration.ofSeconds(5));
	}
	public void waitForElementToVisible(By findby) {
	wait.until(ExpectedConditions.visibilityOfElementLocated(findby));
	}
	public void waitForElementToInVisible(By findby) {
	wait.until(ExpectedConditions.invisibilityOfElementLocated(findby));
	}
	public void waitForelementToBeClickable(WebElement findby) {
		wait.until(ExpectedConditions.elementToBeClickable(findby));
	}
	public void scrollUntilVisible(WebElement element) {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);",element);
	}
}
