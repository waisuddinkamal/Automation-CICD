package reports;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.IAnnotationTransformer;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;

/**
 * Retry listener that retries a failed test once.
 *
 * It implements both IRetryAnalyzer (to decide when to retry) and
 * IAnnotationTransformer (so the analyzer is attached automatically
 * to tests that don't already specify a retryAnalyzer).
 */
public class RetryListener implements IRetryAnalyzer, IAnnotationTransformer {

    private int retryCount = 0;
    private static final int maxRetryCount = 1; // retry once

    @Override
    public boolean retry(ITestResult result) {
        if (retryCount < maxRetryCount) {
            retryCount++;
            System.out.println("[RetryListener] Retrying test " + result.getName() + " (attempt " + (retryCount + 1) + ")");
            return true;
        }
        return false;
    }

    @Override
    public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
        // Some TestNG versions don't expose a getter for the retryAnalyzer on ITestAnnotation,
        // so set it unconditionally to ensure a retry analyzer is attached.
        annotation.setRetryAnalyzer(RetryListener.class);
    }
}