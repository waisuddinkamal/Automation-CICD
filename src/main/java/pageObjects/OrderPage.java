package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponent.abstractComponent;

public class OrderPage extends abstractComponent {

	WebDriver driver;

	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	

	@FindBy(css = "tr td:nth-child(3)")
	List<WebElement> productNames;


	public boolean veryfyOrderDisplay(String productName) {
		boolean mutch = productNames.stream().anyMatch(product -> product.getText().equalsIgnoreCase(productName));
		return mutch;
	}
}