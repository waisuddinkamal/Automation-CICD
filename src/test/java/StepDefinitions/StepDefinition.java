package StepDefinitions;

import java.io.IOException;
import java.util.List;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.CartPage;
import pageObjects.CheckOutPage;
import pageObjects.LandingPage;
import pageObjects.confirmationPage;
import pageObjects.productCatalog;
import testComponents.BaseTest;

public class StepDefinition extends BaseTest{
	
	public productCatalog productPage;
	public confirmationPage confirmationPage;
	String countryName = "India";
	
	
	public LandingPage landingPage;

	   @Given("I landed on the ecommerce webpage")
	    public void i_landed_on_the_ecommerce_webpage() throws IOException {
	        landingPage = launchApplication();
	    }

	    @Given("^I logged in to ecommerce website with (.+) and (.+)$")
	    public void I_logged_in_to_ecommerce_website_with(String userName, String password) {
	        productPage = landingPage.loginApplication(userName, password);
	    }
	
	@When("^I add (.+) to the cart$")
	public void I_add_to_the_cart(String productName) {
		List<WebElement> products = productPage.getPdouctsList();
		productPage.addProductToCart(productName);
	}
	
	@When("^I checkout (.+) and submit the order$")
	public void I_checkout_and_submit_the_order(String productName){
		CartPage cartPage = productPage.goToCartPage();
		boolean match = cartPage.veryfyProductInCart(productName);
		Assert.assertTrue(match);
		CheckOutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry(countryName);
		confirmationPage = checkoutPage.submitOrder();
	}
	
	@Then("The {string} message display on the confirmation page")
	public void Then_The_message_display_on_the_confirmation_page(String string) {
		String confMsg = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confMsg != null && confMsg.toUpperCase().contains(string));
		driver.close();
		
	}
	
	@Then("I should see the Error message {string}")
	public void i_should_see_the_error_message(String errorMessage) {
	    Assert.assertEquals(errorMessage, landingPage.getErrorMessage());
	    tearDown();
	}

	

}
