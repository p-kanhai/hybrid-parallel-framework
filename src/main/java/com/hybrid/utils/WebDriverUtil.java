package com.hybrid.utils;

import com.hybrid.reports.ReportLogger;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import static com.hybrid.constant.GeneralConstant.FLAG_TRUE;
import static com.hybrid.constant.WebAppConstant.VERY_LOW;

public class WebDriverUtil {

    private WebDriver driver;
    private WebDriverWait webDriverWait;

    private Actions actions;
    private JavascriptExecutor js;

    public WebDriverUtil(WebDriver driver, int webDriverWaitInSec) {
        this.driver = driver;
        actions = new Actions(driver);
        initializeWebDriverWait(webDriverWaitInSec);
        js = (JavascriptExecutor) driver;
    }

    private void initializeWebDriverWait(int webDriverWaitInSec) {
        webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(webDriverWaitInSec));
    }

    public void navigateToUrl(String url) {
        driver.get(url);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void refreshUrl(By verifyElementBy) {
        String url = driver.getCurrentUrl();
        navigateToUrl(url);
        waitForAllElementsVisibility(verifyElementBy);
        ReportLogger.verify("Page refreshed successfully",  !getElements(verifyElementBy).isEmpty(), FLAG_TRUE);
    }

    public void waitForElementVisibility(By by) {
        try {
            webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(by));
        } catch (Exception e) {
            System.err.println(String.format("Wait time exceed to check visibility of element using xpath\n%s", by));
        }
    }

    public void waitForElementClickable(By by) {
        try {
            webDriverWait.until(ExpectedConditions.elementToBeClickable(by));
        } catch (Exception e) {
            System.err.println(String.format("Wait time exceed to check if element is clickable using xpath\n%s", by));
        }
    }

    public void waitForAllElementsVisibility(By by) {
        try {
            webDriverWait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(by));
        } catch (Exception e) {
            System.err.println(String.format("Wait time exceed to check if all the elements are visible using xpath\n%s", by));
        }
    }

    public void waitForElementInvisibility(By by) {
        try {
            webDriverWait.until(ExpectedConditions.invisibilityOfElementLocated(by));
        } catch (Exception e) {
            System.err.println(String.format("Wait time exceed to check if element is invisible using xpath\n%s", by));
        }
    }

    public void waitForAllElementsInvisibility(By by) {
        try {
            webDriverWait.until(ExpectedConditions.invisibilityOfElementLocated(by));
        } catch (Exception e) {
            System.err.println(String.format("Wait time exceed to check if all the element are invisible using xpath\n%s", by));
        }
    }

    public List<WebElement> getElements(By by) {
        try {
            return driver.findElements(by);
        } catch (Exception e) {
            System.err.println(String.format("Unable to get elements using xpath\n%s", by));
            return null;
        }
    }

    public WebElement getElement(By by) {
        try {
            if (!getElements(by).isEmpty())
                return driver.findElement(by);
            else
                return null;
        } catch (Exception e) {
            System.err.println(String.format("Unable to get element using xpath\n%s", by));
            return null;
        }
    }

    public List<String> getListOfTextOfElements(By by) {
        List<String> texts = null;
        List<WebElement> elements = getElements(by);
        try {
            if (elements != null && !elements.isEmpty()) {
                texts = new LinkedList<>();
                for (WebElement element : elements) {
                    texts.add(element.getText() != null ? element.getText().trim() : "");
                }
            }
        } catch (Exception e) {
            System.err.println(String.format("Issue while capturing text of elements using xpath\n%s", by));
        }
        return texts;
    }

    public List<String> getListOfTextOfElements(List<WebElement> elements) {
        List<String> texts = null;
        try {
            if (elements != null && !elements.isEmpty()) {
                texts = new LinkedList<>();
                for (WebElement element : elements) {
                    texts.add(element.getText() != null ? element.getText().trim() : "");
                }
            }
        } catch (Exception e) {
            System.err.println("Issue while capturing text of elements");
        }
        return texts;
    }

    public void click(By by) {
        WebElement element = getElement(by);
        if (element != null) {
            element.click();
        }
    }

    public void actionsSingleClick(By by) {
        WebElement element = getElement(by);
        if (element != null) {
            actions.click().perform();
        }
    }

    public void actionsDoubleClick(By by) {
        WebElement element = getElement(by);
        if (element != null) {
            actions.doubleClick().perform();
        }
    }

    public void clear(By by) {
        WebElement element = getElement(by);
        if (element != null)
            element.clear();
    }

    public void clearByKey(By by) {
        WebElement element = getElement(by);
        if (element != null) {
            element.sendKeys(Keys.CONTROL, "a");
            element.sendKeys(Keys.DELETE);
        }
    }

    private void clear(WebElement element) {
        element.clear();
    }

    public void type(By by, String message) {
        WebElement element = getElement(by);
        if (element != null)
            element.sendKeys(message);
    }

    public void typeLetterOneByOne(By by, String message) {
        WebElement element = getElement(by);
        if (element != null) {
            clear(element);
            char[] chrs = message != null ? message.trim().toCharArray() : null;

            if (chrs != null)
                for (char chr : chrs) {
                    element.sendKeys("" + chr);
                    SleepUtil.sleepForMilliSec(VERY_LOW);
                }
        }
    }

    public void typeKey(By by, Keys key) {
        WebElement element = getElement(by);
        if (element != null)
            element.sendKeys(key);
    }

    public void typeMultipleKeys(By by, Keys[] keys) {
        WebElement element = getElement(by);
        if (element != null)
            for (Keys key : keys) {
                element.sendKeys(key);
                SleepUtil.sleepForMilliSec(VERY_LOW);
            }
    }

    public void selectByVisibleText(By by, String visibleText) {
        WebElement element = getElement(by);
        if (element != null) {
            Select select = new Select(element);
            select.selectByVisibleText(visibleText);
        }
    }

    public void selectByValue(By by, String value) {
        WebElement element = getElement(by);
        if (element != null) {
            Select select = new Select(element);
            select.selectByValue(value);
        }
    }

    public void selectByIndex(By by, int index) {
        WebElement element = getElement(by);
        if (element != null) {
            Select select = new Select(element);
            select.selectByIndex(index);
        }
    }

    public List<WebElement> getAllOptions(By by) {

        WebElement element = getElement(by);
        if (element != null) {
            Select select = new Select(element);
            return select.getOptions();
        } else
            return null;
    }

    public String getSelectedOptionText(By by) {
        WebElement element = getElement(by);
        if (element != null) {
            Select select = new Select(element);
            return select.getFirstSelectedOption().getText();
        } else
            return null;
    }

    public void deselectAll(By by) {
        WebElement element = getElement(by);
        if (element != null) {
            Select select = new Select(element);
            select.deselectAll();
        }
    }

    public void scrollToTop() {
        try {
            js.executeScript("window.scrollTo(0, 0);");
        } catch (Exception e) {
            System.err.println("Unable to scroll to top of the page");
        }
    }

    public void scrollToBottom() {
        try {
            js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        } catch (Exception e) {
            System.err.println("Unable to scroll to bottom of the page");
        }
    }

    public void scrollToElement( By by) {
        WebElement element = getElement(by);
        if (element != null) {
            js.executeScript("arguments[0].scrollIntoView(true);", element);
        }
    }

    public void focusOnElement(WebDriver driver, By by) {
        WebElement element = getElement(by);
        if (element != null) {
            js.executeScript("arguments[0].focus();", element);
        }
    }

    public void scrollByCoordinate(WebDriver driver, int xPixels, int yPixels) {
        try {
            js.executeScript("window.scrollBy(arguments[0], arguments[1]);", xPixels, yPixels);
        } catch (Exception e) {
            System.err.println(String.format("Unable to scroll to coordinates (%d, %d) of the page", xPixels, yPixels));
        }
    }
}
