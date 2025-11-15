package com.hybrid.reports;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.hybrid.base.DriverFactory;
import com.hybrid.utils.ScreenshotUtil;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;


public class ReportLogger {

    // ThreadLocal SoftAssert for parallel safety
    private static final ThreadLocal<SoftAssert> softAssert = ThreadLocal.withInitial(SoftAssert::new);

    // Get WebDriver for screenshots
    private static WebDriver getDriver() {
        return DriverFactory.getDriver();
    }


    // Internal logging helper
    private static void log(Status status, String headerMessage, String message, boolean withScreenshot) {
        ExtentTest test = ExtentTestManager.getTest();
        if (withScreenshot) {
            String screenshotPath = ScreenshotUtil.captureToFile(getDriver());
            if (screenshotPath != null && !screenshotPath.trim().isEmpty()) {
                test.createNode(message).log(status, message).addScreenCaptureFromPath(screenshotPath);
                return;
            }
        }
        test.createNode(headerMessage).log(status, message);
    }

    // ===================== LOGGING =====================
    public static void logInfo(String message) {
        log(Status.INFO, message, message, false);
    }

    public static void logInfo(String headerMessage, String message) {
        log(Status.INFO, headerMessage, message, false);
    }

    public static void logInfo(String message, boolean withScreenshot) {

        log(Status.INFO, message, message, withScreenshot);
    }

    public static void logPass(String message) {

        log(Status.PASS, message, message, false);
    }

    public static void logPass(String message, boolean withScreenshot) {

        log(Status.PASS, message, message, withScreenshot);
    }

    public static void logWarning(String message) {

        log(Status.WARNING, message, message, false);
    }

    public static void logWarning(String message, boolean withScreenshot) {
        log(Status.WARNING, message, message, withScreenshot);
    }

    // Hard fail - stops test immediately
    public static void logFail(String message) {
        log(Status.FAIL, message, message, false);
        softAssert.get().fail(message);
        throw new AssertionError(message);
    }

    public static void logFail(String message, boolean withScreenshot) {
        log(Status.FAIL, message, message, withScreenshot);
        softAssert.get().fail(message);
        throw new AssertionError(message);
    }

    // ===================== VERIFY =====================

    /**
     * Soft verify: logs pass/fail but does not stop test execution.
     * Actual assertion happens on assertAll().
     */
    public static void verify(String message, Object expected, Object actual) {
        boolean condition = expected instanceof String && actual instanceof String ? ((String) expected).equalsIgnoreCase((String) actual) : expected == actual;

        if (condition)
            logPass("<b>PASSED</b> | " + message + "<br><b>Expected: </b>" + expected + " | <b>Actual: </b>" + actual);
        else {
            logWarning("<b>WARNING</b> | " + message + "<br><b>Expected: </b>" + expected + " | <b>Actual: </b>" + actual);
            softAssert.get().fail("<b>FAILED</b> | " + message + "<br><b>Expected: </b>" + expected + " | <b>Actual: </b>" + actual);
        }
    }

    public static void verify(String message, Object expected, Object actual, boolean withScreenshot) {
        boolean condition = expected instanceof String && actual instanceof String ? ((String) expected).equalsIgnoreCase((String) actual) : expected == actual;

        if (condition)
            logPass("<b>PASSED</b> | " + message + "<br><b>Expected: </b>" + expected + " | <b>Actual: </b>" + actual, withScreenshot);
        else {
            logWarning("<b>WARNING</b> | " + message + "<br><b>Expected: </b>" + expected + " | <b>Actual: </b>" + actual, withScreenshot);
            softAssert.get().fail("<b>FAILED</b> | " + message + "<br><b>Expected: </b>" + expected + " | <b>Actual: </b>" + actual);
        }
    }

    // ===================== SOFT VERIFY =====================
    public static void softVerify(boolean condition, String message) {
        if (condition) logPass(message);
        else {
            logWarning(message);
            softAssert.get().fail(message);
        }
    }

    public static void softVerify(boolean condition, String message, boolean withScreenshot) {
        if (condition) logPass(message, withScreenshot);
        else {
            logWarning(message, withScreenshot);
            softAssert.get().fail(message);
        }
    }

    // ===================== ASSERT ALL =====================

    /**
     * Call at the end of each test to fail test if any soft asserts failed.
     * ThreadLocal ensures parallel safety.
     */
    public static void assertAll() {
        try {
            softAssert.get().assertAll();
        } finally {
            softAssert.remove(); // Clean up ThreadLocal
        }
    }
}







