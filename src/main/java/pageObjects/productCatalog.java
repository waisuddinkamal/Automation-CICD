package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponent.abstractComponent;
import pageObjects.CartPage;

public class productCatalog extends abstractComponent {

	WebDriver driver;

	public productCatalog(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(css = ".mb-3")
	List<WebElement> products;
	
	@FindBy(css = ".ng-animating")
	WebElement spinner;
	
	By productsBy = By.cssSelector(".mb-3");
	By addToCart = By.cssSelector(".card-body button:last-of-type");
	By toastMessage = By.cssSelector("#toast-container");

	public List<WebElement> getPdouctsList() {
		waitforElementToAppear(productsBy);
		return products;

	}

	public WebElement getProductByName(String productName) {

	    // Always load + wait for products before searching
	    List<WebElement> productsList = getPdouctsList();

	    WebElement prod = productsList.stream()
	            .filter(product -> product.findElement(By.cssSelector("b"))
	                    .getText().trim().equalsIgnoreCase(productName.trim()))
	            .findFirst()
	            .orElse(null);

	    if (prod == null) {
	        throw new RuntimeException("Product not found: '" + productName + "'. Available products: " +
	                productsList.stream()
	                        .map(p -> p.findElement(By.cssSelector("b")).getText().trim())
	                        .toList());
	    }

	    return prod;
	}

	public void addProductToCart(String productName) {
	    WebElement prod = getProductByName(productName);
	    prod.findElement(addToCart).click();
	    waitforElementToAppear(toastMessage);
	    waitforElementToDisappear(spinner); // better than hardcoding By again
	}
	
	public CartPage goToCartPage() {
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		return new CartPage(driver);
	}
}