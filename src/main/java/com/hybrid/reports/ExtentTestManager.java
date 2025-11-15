package com.hybrid.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ExtentTestManager {

    private static final ExtentReports extent = ExtentManager.getInstance();

    // Thread-safe test method
    private static final ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    // Map to store class-level tests
    private static final Map<String, ExtentTest> classTestMap = new ConcurrentHashMap<>();

    // Start a class-level test
    public static synchronized ExtentTest startClassTest(Class<?> clazz) {
        String className = clazz.getSimpleName();
        ExtentTest classTest = classTestMap.get(className);
        if (classTest == null) {
            classTest = extent.createTest(className);
            classTestMap.put(className, classTest);
        }
        return classTest;
    }

    public static synchronized ExtentTest startTest(String methodName, String description, Class<?> clazz) {
        ExtentTest classTest = startClassTest(clazz);
        ExtentTest methodTest = classTest.createNode(methodName, description);
        testThread.set(methodTest);
        return methodTest;
    }

    public static ExtentTest getTest() {
        return testThread.get();
    }

    public static void endTest() {
        extent.flush();
    }
}
