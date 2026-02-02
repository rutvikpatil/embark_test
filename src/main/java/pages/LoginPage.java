package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    public final String loginPageXpath = "//div[contains(@class, 'card' and contains(., 'Login Form'))]";

    public LoginPage(WebDriver driver, Boolean visible) {
        super(driver);

        if (visible) {
            getElementByXpath(loginPageXpath);
        }
    }
}
