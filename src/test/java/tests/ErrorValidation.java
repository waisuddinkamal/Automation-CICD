package tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.CartPage;
import pageObjects.productCatalog;
import testComponents.BaseTest;

public class ErrorValidation extends BaseTest {

	@Test (groups = {"ErrorHandling"})
	public void LoginErrorValidation() throws IOException {
		loginPage.loginApplication("waisuddinkamal@gmail.con", "Demo@123");
		Assert.assertEquals("Incorrect email or password.", loginPage.getErrorMessage());

	}
	@Test (groups = {"ErrorHandling"})
	public void productErrorValidation() throws IOException {
		String productName = "ZARA COAT 3";

		productCatalog productPage = loginPage.loginApplication("emrankamal@gmail.com", "Demo@123");
		List<WebElement> products = productPage.getPdouctsList();
		productPage.addProductToCart(productName);
		CartPage cartPage = productPage.goToCartPage();
		boolean match = cartPage.veryfyProductInCart("ZARA COAT 33");
		Assert.assertFalse(match);

	}
}