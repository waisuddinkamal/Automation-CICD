package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponent.abstractComponent;

public class LandingPage extends abstractComponent {

	WebDriver driver;

	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "userEmail")
	WebElement userEmail;

	@FindBy(id = "userPassword")
	WebElement userPassword;

	@FindBy(id = "login")
	WebElement loginBtn;

	@FindBy(css = ".toast-error")
	WebElement incorrectLogin;

	public String getErrorMessage() {
		waitforElementToAppear(incorrectLogin);
		 return incorrectLogin.getText();

	}

	public void URL() {
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}

	public productCatalog loginApplication(String email, String password) {
		userEmail.sendKeys(email);
		userPassword.sendKeys(password);
		loginBtn.click();
		productCatalog productPage = new productCatalog(driver);
		return productPage;

	}

}
