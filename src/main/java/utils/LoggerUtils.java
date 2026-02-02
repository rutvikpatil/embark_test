package utils;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import java.io.IOException;
import java.util.List;

public class LoggerUtils {

    private static final Logger logger = LogManager.getLogger(LoggerUtils.class);

    private static ExtentTest getExtentTest() {
        return ExtentListener.getTest();
    }

    public static void attachScreenshot(WebDriver driver, String message) throws IOException {
        if (ExtentListener.getTest() != null) {
            String path = ScreenshotUtils.captureScreenshot(driver, message);

            getExtentTest().info(message, MediaEntityBuilder.createScreenCaptureFromPath(path).build());
        }
    }

    public static void info(String message) {
        logger.info(message);
        if (getExtentTest() != null) {
            getExtentTest().info(message);
        }
    }

    public static void warning(String message) {
        logger.warn(message);
        if (getExtentTest() != null) {
            getExtentTest().warning(message);
        }
    }

    public static void error(String message) {
        logger.error(message);
        if (getExtentTest() != null) {
            getExtentTest().fail(message);
        }
    }

    public static void pass(String message) {
        logger.info("[PASS] " + message);
        if (getExtentTest() != null) {
            getExtentTest().pass(message);
        }
    }

    public static void fail(String message) {
        logger.error("[FAIL] " + message);
        if (getExtentTest() != null) {
            getExtentTest().fail(message);
        }
    }

    public static void debug(String message) {
        logger.info("[DEBUG] " + message);
    }

    public static void testStep(String message) {
        logger.info("[TEST STEP] " + message);
        if (getExtentTest() != null) {
            getExtentTest().info(message);
        }
    }

    public static void verifyElementExists(List<WebElement> elementObjectList, String verificationMessage) {
        boolean exists = (elementObjectList != null && !elementObjectList.isEmpty());

        if (exists) {
            pass(verificationMessage);
        } else {
            fail(verificationMessage);
            Assert.fail(verificationMessage);
        }
    }

    public static void compareTextIgnoreCase(String expectedValue, String actualValue, String verificationMessage) {
        if (actualValue.equalsIgnoreCase(expectedValue)) {
            pass(verificationMessage);
        } else {
            fail(verificationMessage);
            Assert.fail(verificationMessage);
        }
    }

    public static void verifyElementDisappears(Boolean status, String verificationMessage) {
        if (status) {
            pass(verificationMessage);
        } else {
            fail(verificationMessage);
            Assert.fail(verificationMessage);
        }
    }
}
