package com.hybrid.listener;

import com.aventstack.extentreports.Status;
import com.hybrid.base.DriverFactory;
import com.hybrid.reports.ExtentManager;
import com.hybrid.reports.ExtentTestManager;
import com.hybrid.reports.ReportLogger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        ExtentManager.init();
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.flush();
    }

    @Override
    public void onTestStart(ITestResult result) {
        String methodName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription() != null ? result.getMethod().getDescription() : "Execution started";
        Class<?> clazz = result.getTestClass().getRealClass();
        ExtentTestManager.startTest(methodName, description, clazz);
        ExtentTestManager.getTest().log(Status.INFO, "Starting Test: " + methodName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        try {
            ReportLogger.assertAll();
        } catch (Throwable e) {
            ExtentTestManager.getTest().log(Status.FAIL, e.getMessage());
        }
        ExtentTestManager.getTest().log(Status.PASS, "Test Passed: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            ReportLogger.assertAll();
        } catch (Throwable e) {
            ExtentTestManager.getTest().log(Status.FAIL, e.getMessage());
        }
        ExtentTestManager.getTest().log(Status.FAIL, result.getThrowable());
        /*if (DriverFactory.getDriver() != null)
            DriverFactory.quitDriver();*/
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        try {
            ReportLogger.assertAll();
        } catch (Throwable e) {
            ExtentTestManager.getTest().log(Status.FAIL, e.getMessage());
        }
        ExtentTestManager.getTest().log(Status.SKIP, "Test Skipped: " + result.getMethod().getMethodName());
    }
}
