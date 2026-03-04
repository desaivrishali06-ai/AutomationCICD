package rahulshettyacademy.TestComponents;

import org.testng.ITestListener;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import rahulshettyacademy.resources.ExtentReporterNG;

public class Listeners extends BaseTest implements ITestListener {
	ExtentTest test;
	ExtentReports extent= ExtentReporterNG.getReportObject();
	ThreadLocal<ExtentTest> extentTest= new ThreadLocal<ExtentTest>();//Thread safe

    @Override
    public void onTestStart(ITestResult result) {
    	test=extent.createTest(result.getMethod().getMethodName());
    	extentTest.set(test); //assign unique thread id
    }

    @Override
    public void onTestSuccess(ITestResult result) {
    extentTest.get().log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        extentTest.get().fail(result.getThrowable());

        try {
            // Get driver from actual test class
            driver = (WebDriver) result.getTestClass()
                    .getRealClass()
                    .getField("driver")
                    .get(result.getInstance());

            String filePath = getScreenshot(result.getMethod().getMethodName(),driver);
            extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
    }

    @Override
    public void onStart(ITestContext context) {
    }

    @Override
    public void onFinish(ITestContext context) {
    	extent.flush();
    }
}