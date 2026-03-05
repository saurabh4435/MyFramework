package utils;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.*;

public class TestListeners implements ITestListener {

    // Extent instance
    ExtentReports extent = ExtentManager.getInstance(); 

    // One test object per execution
    ExtentTest test;

    // ================================
    // Test Start
    // ================================
    @Override
    public void onTestStart(ITestResult result) {

        // If DataProvider is used, show parameters in report
        String testName = result.getMethod().getMethodName();

        if (result.getParameters().length > 0) {
            testName = testName + " - " + result.getParameters()[0]; 
        }

        test = extent.createTest(testName);

        System.out.println("Test Started: " + testName);
    }

    // ================================
    // Test Success
    // ================================
    @Override
    public void onTestSuccess(ITestResult result) {

        test.pass("Test Passed");

        System.out.println("Test Passed: " + result.getName());
    }

    // ================================
    // Test Failure
    // ================================
    @Override
    public void onTestFailure(ITestResult result) {

        test.fail(result.getThrowable());

        System.out.println("Test Failed: " + result.getName());

        try {
            String path = ScreenshotUtil.captureScreenshot(result.getName());

            test.addScreenCaptureFromPath(path);

            System.out.println("Screenshot saved at: " + path);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================================
    // Test Skipped
    // ================================
    @Override
    public void onTestSkipped(ITestResult result) {

        test.skip("Test Skipped");

        System.out.println("Test Skipped: " + result.getName());
    }

    // ================================
    // Finish Execution
    // ================================
    @Override
    public void onFinish(ITestContext context) {

        extent.flush();  // VERY IMPORTANT

        System.out.println("Report Generated Successfully.");
    }
}