package tests;

import java.io.IOException;
import java.util.List;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.CartPage;
import pageObjects.CheckOutPage;
import pageObjects.confirmationPage;
import pageObjects.productCatalog;
import testComponents.BaseTest;

public class StandAlonTest extends BaseTest {

	@Test
	public void submitOrderTest() throws IOException {
		String productName = "ZARA COAT 3";
		String countryName = "India";
		productCatalog productPage = loginPage.loginApplication("waisuddinkamal@gmail.com", "Demo@123");
		List<WebElement> products = productPage.getPdouctsList();
		productPage.addProductToCart(productName);
		CartPage cartPage = productPage.goToCartPage();
		boolean match = cartPage.veryfyProductInCart(productName);
		Assert.assertTrue(match);
		CheckOutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry(countryName);
		confirmationPage confirmationPage = checkoutPage.submitOrder();
		String confMsg = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confMsg.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

	}

}