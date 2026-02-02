package base;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

import utils.LoggerUtils;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;
    protected JavascriptExecutor javaScriptExecutor;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.javaScriptExecutor = (JavascriptExecutor) driver;

    }

    protected void retryOnStale(Runnable action) {
        int retryCount = 1;
        int maxRetries = 5;

        while (retryCount <= maxRetries) {
            try {
                action.run();
                return;
            } catch (StaleElementReferenceException e) {
                if (retryCount == maxRetries) {
                    throw e;
                }
                LoggerUtils.debug(String.format("Retry Count %d: Stale Element found", retryCount));
                retryCount++;

            }
        }
    }

    public WebElement getElementByXpath(String xpath) {
        LoggerUtils.debug(String.format("Find Element %s", xpath));

        try {
            return this.wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
        } catch (Exception e) {
            LoggerUtils.error(String.format("Element Not Found %s: %s", xpath, e));
        }

        return null;
    }

    public WebElement getElementPresenceByXpath(String xpath) {
        LoggerUtils.debug(String.format("Find Element %s is present", xpath));

        try {
            return this.wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));
        } catch (Exception e) {
            LoggerUtils.error(String.format("Element Presence Not Found %s: %s", xpath, e));
        }

        return null;
    }

    public List<WebElement> getElementsByXpath(String xpath) {
        LoggerUtils.debug(String.format("Find Elements with %s xpath", xpath));

        try {
            return this.wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(xpath)));
        } catch (Exception e) {
            LoggerUtils.error(String.format("Elements Not Found with %s xpath: %s", xpath, e));
        }

        return null;
    }

    private void __javaScriptClickElement(WebElement elementObject) {
        javaScriptExecutor.executeScript("arguments[0].click();", elementObject);
    }

    public void javaScriptClickElement(String xpath) {
        LoggerUtils.testStep(String.format("Click Element %s", xpath));
        WebElement elementObject = getElementByXpath(xpath);

        try {
            retryOnStale(() -> __javaScriptClickElement(elementObject));
        } catch (Exception e) {
            LoggerUtils.error(String.format("Cannot click Element %s: %s", xpath, e));
        }
    }

    private void __clickElement(WebElement elementObject) {
        this.wait.until(ExpectedConditions.elementToBeClickable(elementObject)).click();
    }

    public void clickElement( String xpath){
        LoggerUtils.testStep(String.format("Click Element %s", xpath));
        WebElement elementObject = getElementByXpath(xpath);

        try {
            retryOnStale(() -> __clickElement(elementObject));
        } catch (Exception e) {
            LoggerUtils.error(String.format("Cannot click Element %s: %s", xpath, e));
        }
    }

    private void __typeOnElement(WebElement elementObject, String text) {
        elementObject.clear();
        elementObject.sendKeys(text);
    }

    public WebElement typeOnElement(String xpath, String text) {
        LoggerUtils.testStep(String.format("Type %s on Element %s", text, xpath));
        WebElement elementObject = getElementByXpath(xpath);

        try {
            retryOnStale(() -> __typeOnElement(elementObject, text));
            return elementObject;
        } catch (Exception e) {
            LoggerUtils.error(String.format(String.format("Cannot type on Element %s: %s", xpath, e)));
        }

        return null;
    }

    public String getErrorMessageXpath(String expectedMessage) {
        return String.format("//span[@class='help-block' and text()='%s']", expectedMessage);
    }

    public String getNotificationMessageXpath(String notification) {
        return String.format("//div[@class='notification-title' and text()='%s']", notification);
    }

    public void selectDropDownOption(String option) {
        clickElement(String.format("//span[@class='pac-matched' and text()='%s']", option));
    }

    public void __waitForInternalText(String xpath, String expectedText) {
        WebElement elementObject = getElementByXpath(xpath);
        this.wait.until(ExpectedConditions.textToBePresentInElement(elementObject, expectedText));
    }

    public void waitForInternalText(String xpath, String expectedText) {
        retryOnStale(() -> __waitForInternalText(xpath, expectedText));
    }

    public void waitForValueMatch(WebElement elementObject, String expectedValue) {
        wait.until(ExpectedConditions.textToBePresentInElementValue(elementObject, expectedValue));
    }

    public String getCurrentWindowHandle() {
        return this.driver.getWindowHandle();
    }

    public void switchToWindow(String windowHandle) {
        driver.switchTo().window(windowHandle);
    }

    public void switchToNewWindow(String currentWindowHandle) {
        this.wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        for (String windowHandle : this.driver.getWindowHandles()) {
            if (!currentWindowHandle.contentEquals(windowHandle)) {
                switchToWindow(windowHandle);
                break;
            }
        }

    }

    public String getElementText(String xpath) {
        return getElementByXpath(xpath).getText();
    }

    public Boolean waitForElementToDisappear(String xpath) {
        return this.wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(xpath)));
    }
}
