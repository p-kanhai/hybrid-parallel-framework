package com.hybrid.test.base;

import com.hybrid.base.DriverFactory;
import com.hybrid.reports.ExtentTestManager;
import com.hybrid.utils.ExecutionConfigUtil;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.util.Arrays;

public class BaseTest {

    public WebDriver driver;
    public ExecutionConfigUtil executionConfigUtil;
    private boolean isApiOnlyGroup = false;


    @BeforeClass(alwaysRun = true)
    public void setup(ITestContext context) {

        executionConfigUtil = ExecutionConfigUtil.getInstance();
        String[] groups = context.getExcludedGroups();

        if (!Arrays.asList(groups).contains("APIONLY")) {
            isApiOnlyGroup = true;
            DriverFactory.initDriver();
            driver = DriverFactory.getDriver();
            System.out.println(String.format("[%d] WebDriver initialized for [%s] ", Thread.currentThread().getId(), context.getName()));
//            ExtentTestManager.getTest().info("Browser initialized successfully");
        } else
            System.out.println(String.format("[%d] No WebDriver initialized for [%s] ", Thread.currentThread().getId(), context.getName()));


    }

    @AfterClass(alwaysRun = true)
    public void tearDown(ITestContext context) {
        if (isApiOnlyGroup && DriverFactory.getDriver() != null) {
            DriverFactory.quitDriver();
            ExtentTestManager.getTest().info("Browser closed successfully");
            System.out.println(String.format("[%d] WebDriver quit for [%s] ", Thread.currentThread().getId(), context.getName()));
        } else
            System.out.println(String.format("[%d] No WebDriver present to quit for [%s] ", Thread.currentThread().getId(), context.getName()));
    }

}
