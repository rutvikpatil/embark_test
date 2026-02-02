package base;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;

import java.io.IOException;
import java.lang.reflect.Method;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import utils.ScreenshotUtils;
import utils.ExcelUtils;
import utils.LoggerUtils;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setup(Method method) {
        LoggerUtils.info("Launching Chrome Browser for test: " + method.getName());

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.embark.org/?ref=madewithvuejs.com");

        LoggerUtils.info("Creating Extent Test instance for: " + method.getName());
    }

    @AfterMethod
    public void tearDown(ITestResult result) throws IOException {
        String testName = result.getName();

        if (result.getStatus() == ITestResult.FAILURE) {
            ExcelUtils.writeResult(testName, "FAIL");
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            ExcelUtils.writeResult(testName, "PASS");
        }

        LoggerUtils.info("Closing browser for test: " + testName);
        driver.quit();
    }

    public WebDriver getDriver() {
        return driver;
    }
}
