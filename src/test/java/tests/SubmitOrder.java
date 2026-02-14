package tests;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pageObjects.CartPage;
import pageObjects.CheckOutPage;
import pageObjects.OrderPage;
import pageObjects.confirmationPage;
import pageObjects.productCatalog;
import testComponents.BaseTest;

public class SubmitOrder extends BaseTest {
	String productName = "ZARA COAT 3";

	@Test(dataProvider = "getData", groups = { "purchase" })
	public void submitOrderTest(HashMap<String, String> input) throws IOException {

		String countryName = "India";
		productCatalog productPage = loginPage.loginApplication(input.get("email"), input.get("password"));
		List<WebElement> products = productPage.getPdouctsList();
		productPage.addProductToCart(input.get("product"));
		CartPage cartPage = productPage.goToCartPage();
		boolean match = cartPage.veryfyProductInCart(input.get("product"));
		Assert.assertTrue(match);
		CheckOutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry(countryName);
		confirmationPage confirmationPage = checkoutPage.submitOrder();
		String confMsg = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confMsg != null && confMsg.toUpperCase().contains("THANKYOU"));

		// Verify order appears in Order History using the same session
		OrderPage orderPage = productPage.goToOrderPage();
		boolean orderFound = orderPage.veryfyOrderDisplay(input.get("product"));
		Assert.assertTrue(orderFound, "Order not found in order history for product: " + input.get("product"));

	}
	
	
	@DataProvider
	public Object getData() throws IOException {
		List<HashMap<String, String>> data = getDataJsonToMap(
				(System.getProperty("user.dir") + "/src/test/java/Data/perchesOrder.json"));
		return new Object[][] { { data.get(0) }, { data.get(1) } };
	}

}