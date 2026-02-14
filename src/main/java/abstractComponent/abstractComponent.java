package abstractComponent;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageObjects.OrderPage;
import pageObjects.CartPage;

public class abstractComponent {

	 WebDriver driver;

	    // Rahul Shetty site overlay
	    private By spinnerOverlay = By.cssSelector(".ngx-spinner-overlay");

	    public abstractComponent(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(css = "[routerlink*='cart']")
	    WebElement cartHeader;

	    @FindBy(css = "[routerlink*='myorders']")
	    WebElement orderHeader;

	    public void waitforElementToAppear(By findBy) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	        wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	    }

	    public void waitforElementToAppear(WebElement ByFind) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	        wait.until(ExpectedConditions.visibilityOf(ByFind));
	    }

	    public void waitforElementToDisappear(WebElement element) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	        wait.until(ExpectedConditions.invisibilityOf(element));
	    }

	    public void waitforElementToDisappear(By findBy, int seconds) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
	        wait.until(ExpectedConditions.invisibilityOfElementLocated(findBy));
	    }

	    // NEW helper (doesn't break anything)
	    private void waitForSpinnerOverlayToDisappear(int seconds) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
	        // if overlay is not present, this completes quickly
	        wait.until(ExpectedConditions.invisibilityOfElementLocated(spinnerOverlay));
	    }

	    public CartPage goToCartPage() {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	        // 1) Wait for overlay/spinner to go away (main fix)
	        waitForSpinnerOverlayToDisappear(15);

	        // 2) Now wait for cart header to be clickable
	        wait.until(ExpectedConditions.elementToBeClickable(cartHeader));

	        // 3) Click
	        cartHeader.click();

	        return new CartPage(driver);
	    }

	    public OrderPage goToOrderPage() {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	        // same protection here too
	        waitForSpinnerOverlayToDisappear(15);
	        wait.until(ExpectedConditions.elementToBeClickable(orderHeader));
	        orderHeader.click();

	        return new OrderPage(driver);
	    }
	}
