package testComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageObjects.LandingPage;

public class BaseTest {
	protected LandingPage loginPage;
	public WebDriver driver;

	public WebDriver initializeDriver() throws IOException {
		Properties prop = new Properties();
	    try (FileInputStream fis = new FileInputStream(
	            System.getProperty("user.dir") + "/src/main/java/resources/GlobalData.properties")) {
	        prop.load(fis);
	    }

	    // Priority: terminal > properties file > default
	    String browserName = System.getProperty("browser") != null
	            ? System.getProperty("browser")
	            : prop.getProperty("browser", "chrome");

	    // Headless flag: -Dheadless=true
	    boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

	    // Optional: allow browserName like "chrome-headless"
	    if (browserName.toLowerCase().contains("headless")) {
	        headless = true;
	        browserName = browserName.toLowerCase().replace("-headless", "");
	    }

	    System.out.println("Running tests on browser: " + browserName + " | headless=" + headless);

	    switch (browserName.toLowerCase()) {

	        case "chrome": {
	            ChromeOptions options = new ChromeOptions();
	            if (headless) {
	                // New headless mode (recommended)
	                options.addArguments("--headless=new");
	                // Always set a size in headless for consistent behavior
	                options.addArguments("--window-size=1440,900");
	            }
	            WebDriverManager.chromedriver().setup();
	            driver = new ChromeDriver(options);
	            break;
	        }

	        case "firefox": {
	            FirefoxOptions options = new FirefoxOptions();
	            if (headless) {
	                options.addArguments("-headless");
	            }
	            WebDriverManager.firefoxdriver().setup();
	            driver = new FirefoxDriver(options);

	            // Firefox sometimes ignores window-size args; set it after driver creation
	            if (headless) {
	                driver.manage().window().setSize(new Dimension(1440, 900));
	            }
	            break;
	        }

	        case "edge": {
	            EdgeOptions options = new EdgeOptions();
	            if (headless) {
	                options.addArguments("--headless=new");
	                options.addArguments("--window-size=1440,900");
	            }
	            WebDriverManager.edgedriver().setup();
	            driver = new EdgeDriver(options);
	            break;
	        }

	        default: {
	            System.out.println("Browser not supported. Defaulting to Chrome.");
	            ChromeOptions options = new ChromeOptions();
	            if (headless) {
	                options.addArguments("--headless=new");
	                options.addArguments("--window-size=1440,900");
	            }
	            WebDriverManager.chromedriver().setup();
	            driver = new ChromeDriver(options);
	            break;
	        }
	    }

	    // Don’t rely on maximize in headless; window-size handles it
	    if (!headless) {
	        driver.manage().window().maximize();
	    }

	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    return driver;
	}
	//String to Map using Jackson databind 
	public List<HashMap<String, String>> getDataJsonToMap(String path) throws IOException {

		String jsonContent = FileUtils.readFileToString(new File(path), StandardCharsets.UTF_8);
		
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent,
				new TypeReference<List<HashMap<String, String>>>() {
				});
		return data;
	}

	@BeforeMethod(alwaysRun = true)
	public LandingPage launchApplication() throws IOException {
	    driver = initializeDriver();
	    LandingPage landingPage = new LandingPage(driver);
	    landingPage.URL();
	    return landingPage;
	}


	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		driver.quit();
	}

	// Expose the WebDriver instance so listeners/utilities can capture screenshots
	public WebDriver getDriver() {
		return this.driver;
	}

}