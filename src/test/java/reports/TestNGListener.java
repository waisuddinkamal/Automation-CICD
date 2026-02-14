package reports;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import testComponents.BaseTest;
import utils.ScreenshotUtil;

/**
 * TestNG listener to wire ExtentReports with the test execution.
 * Uses ThreadLocal to maintain thread-safe ExtentTest instances for parallel runs.
 */
public class TestNGListener implements ITestListener, ISuiteListener {

    private static ExtentReports extent = ExtentReportManager.getExtentReports();
    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
    private Properties configProps = new Properties();

    private void loadConfig() {
        try {
            configProps.load(getClass().getClassLoader().getResourceAsStream("config.properties"));
        } catch (IOException e) {
            // ignore - we'll use defaults
        }
    }

    @Override
    public void onStart(ISuite suite) {
        loadConfig();
        // Diagnostic: print working directory so we can confirm where reports/screenshots are created
        System.out.println("[TestNGListener] Java working dir: " + System.getProperty("user.dir"));
        // Add environment-level system info
        extent.setSystemInfo("Environment", configProps.getProperty("environment", "QA"));
        extent.setSystemInfo("Tester", configProps.getProperty("tester", "Unknown"));
        extent.setSystemInfo("Build", configProps.getProperty("buildVersion", "N/A"));
        extent.setSystemInfo("Browser", configProps.getProperty("browser", "chrome"));
        extent.setSystemInfo("OS", System.getProperty("os.name"));
    }

    @Override
    public void onFinish(ISuite suite) {
        if (extent != null) {
            extent.flush();
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        ExtentTest test = extent.createTest(testName);
        // Assign author and device info from config
        String tester = configProps.getProperty("tester", "QA Engineer");
        String env = configProps.getProperty("environment", "QA");
        String browser = configProps.getProperty("browser", "chrome");
        String build = configProps.getProperty("buildVersion", "N/A");
        test.assignAuthor(tester);
        test.assignCategory(env);
        test.assignDevice(browser + " | build:" + build + " | OS:" + System.getProperty("os.name"));

        if (result.getMethod().getDescription() != null) {
            test.info(result.getMethod().getDescription());
        }
        extentTest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = extentTest.get();
        if (test != null) {
            test.log(Status.PASS, "Test passed");
        } else {
            // Fallback: create an entry so we still see the result
            ExtentTest fallback = extent.createTest(result.getMethod().getMethodName());
            fallback.log(Status.PASS, "Test passed (listener fallback)");
            extentTest.set(fallback);
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = extentTest.get();
        if (test == null) {
            test = extent.createTest(result.getMethod().getMethodName());
            extentTest.set(test);
        }

        test.fail(result.getThrowable());

        // Attempt to take screenshot using WebDriver from the test's BaseTest instance
        Object testClass = result.getInstance();
        if (testClass instanceof BaseTest) {
            BaseTest base = (BaseTest) testClass;
            try {
                String screenshotPath = ScreenshotUtil.takeScreenshot(base.getDriver(), result.getMethod().getMethodName());
                test.fail("Screenshot on failure:", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
            } catch (IOException e) {
                test.warning("Failed to attach screenshot: " + e.getMessage());
            } catch (Exception e) {
                test.warning("Unexpected error capturing screenshot: " + e.getMessage());
            }
        } else {
            test.warning("Test instance is not BaseTest; cannot capture screenshot.");
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = extentTest.get();
        if (test != null) {
            test.log(Status.SKIP, "Test skipped");
        } else {
            ExtentTest fallback = extent.createTest(result.getMethod().getMethodName());
            fallback.log(Status.SKIP, "Test skipped (listener fallback)");
            extentTest.set(fallback);
        }
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // not used
    }

    @Override
    public void onStart(ITestContext context) {
        // not used
    }

    @Override
    public void onFinish(ITestContext context) {
        // not used
    }
}