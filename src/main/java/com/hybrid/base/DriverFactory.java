package com.hybrid.base;


import com.hybrid.enums.BrowserType;
import com.hybrid.exception.TestExecutionException;
import com.hybrid.utils.ExecutionConfigUtil;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import static com.hybrid.constant.WebAppConstant.*;

public class DriverFactory {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void initDriver() {
        ExecutionConfigUtil execConfig = ExecutionConfigUtil.getInstance();
        String strBrowserType = execConfig.getProperty(BROWSER_TYPE);
        boolean isHeadlessRequired = execConfig.getBooleanProperty(IS_HEADLESS_REQUIRED);
        boolean isBrowserResizingRequired = execConfig.getBooleanProperty(IS_BROWSER_RESIZING_REQUIRED);
        int windowHeight = execConfig.getIntegersProperty(WINDOW_HEIGHT);
        int windowWidth = execConfig.getIntegersProperty(WINDOW_WIDTH);

        WebDriver webDriver;
        BrowserType browserType = BrowserType.valueOf(strBrowserType.toUpperCase());
        switch (browserType) {
            case CHROME: {
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                if (isHeadlessRequired)
                    chromeOptions.addArguments("--headless=new");
                if (isBrowserResizingRequired)
                    chromeOptions.addArguments("--window-size=" + windowWidth + "," + windowHeight);

                {
                    chromeOptions.addArguments("--disable-gpu");
                    chromeOptions.addArguments("--remote-allow-origins=*");
                    chromeOptions.addArguments("-icognito");
                    chromeOptions.addArguments("--disable-infobars");
                }
                webDriver = new ChromeDriver(chromeOptions);
                webDriver.manage().deleteAllCookies();
                webDriver.manage().window().maximize();
                break;
            }
            case EDGE: {
                EdgeOptions edgeOptions = new EdgeOptions();
                if (isHeadlessRequired)
                    edgeOptions.addArguments("--headless=new");
                if (isBrowserResizingRequired)
                    edgeOptions.addArguments("--window-size=" + windowWidth + "," + windowHeight);
                {
                    edgeOptions.addArguments("--disable-gpu");
                    edgeOptions.addArguments("--remote-allow-origins=*");
                    edgeOptions.addArguments("-icognito");
                    edgeOptions.addArguments("--disable-infobars");
                }
                webDriver = new EdgeDriver(edgeOptions);
                webDriver.manage().deleteAllCookies();
                webDriver.manage().window().maximize();
                break;
            }
            default:
                throw new TestExecutionException(String.format("Unsupported Browser (%s)", browserType));

        }

        driver.set(webDriver);
    }


    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }

}
