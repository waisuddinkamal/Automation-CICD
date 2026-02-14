package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponent.abstractComponent;

public class CartPage extends abstractComponent {

	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".cartSection h3")
	List<WebElement> cartProduct;

	@FindBy(css = ".totalRow button")
	WebElement checkoutBtn;

	public boolean veryfyProductInCart(String productName) {
		if (cartProduct == null || cartProduct.isEmpty()) {
			return false;
		}
		return cartProduct.stream().anyMatch(cartProd -> productName.equals(cartProd.getText()));
	}

	public CheckOutPage goToCheckout() {
		checkoutBtn.click();
		return new CheckOutPage(driver);

	}
}