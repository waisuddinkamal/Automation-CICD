package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import abstractComponent.abstractComponent;

public class CheckOutPage extends abstractComponent {

	WebDriver driver;

	public CheckOutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(css = "[placeholder='Select Country']")
	WebElement selectCountry;
	
	@FindBy(css = ".action__submit")
	WebElement submitBtn;
	
	By results = By.cssSelector(".ta-results button");

	public void selectCountry(String countryName) {
		selectCountry.sendKeys(countryName);
		waitforElementToAppear(By.cssSelector(".ta-results"));
		List<WebElement> options = driver.findElements(results);
		WebElement selected = options.stream().filter(opt -> opt.getText().trim().equalsIgnoreCase(countryName)).findFirst().orElse(null);
		if (selected != null) {
			selected.click();
		}
	}

	public confirmationPage submitOrder() {
		submitBtn.click();
		return new confirmationPage(driver);

	}

}