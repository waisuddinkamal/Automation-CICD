package reports;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

/**
 * Singleton manager for ExtentReports configuration.
 * Uses ExtentSparkReporter to generate a Spark (HTML) report.
 */
public class ExtentReportManager {
    private static ExtentReports extent;
    private static final String REPORT_DIR = System.getProperty("user.dir") + "/reports";
    private static final String REPORT_FILE = REPORT_DIR + "/ExtentReport.html";

    // Private constructor to prevent instantiation
    private ExtentReportManager() { }

    public static synchronized ExtentReports getExtentReports() {
        if (extent == null) {
            try {
                // Ensure reports folder exists
                Path reportPath = Paths.get(REPORT_DIR);
                if (!Files.exists(reportPath)) {
                    Files.createDirectories(reportPath);
                }
                ExtentSparkReporter spark = new ExtentSparkReporter(REPORT_FILE);
                spark.config().setReportName("Automation Test Results");
                spark.config().setDocumentTitle("Automation Test Report");
                spark.config().setTheme(Theme.STANDARD);
                spark.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");

                extent = new ExtentReports();
                extent.attachReporter(spark);

                // Add system info placeholders (can be overridden by listener using config values)
                extent.setSystemInfo("OS", System.getProperty("os.name"));
                extent.setSystemInfo("Java Version", System.getProperty("java.version"));

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return extent;
    }
}
