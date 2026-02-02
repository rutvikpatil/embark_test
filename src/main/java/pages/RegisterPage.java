package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.File;

public class RegisterPage extends BasePage {

    public final String registerPageXpath = "//div[contains(@class, 'card') and contains(., 'Registration Form')]";
    public final String photoInputXpath = registerPageXpath + "//input[@id='file_photo_profile']";
    public final String nameInputXpath = registerPageXpath + "//label[text()='Name']/following-sibling::input";
    public final String usernameInputXpath = registerPageXpath + "//label[text()='Username']/following-sibling::input";
    public final String emailInputXpath = registerPageXpath + "//label[text()='E-mail']/following-sibling::input";
    public final String passwordInputXpath = registerPageXpath + "//label[text()='Password']/following-sibling::input";
    public final String passwordConfirmationInputXpath = registerPageXpath + "//label[text()='Password confirmation']/following-sibling::input";
    public final String locationTitleXpath = registerPageXpath + "//label[text()='Location']";
    public final String locationInputXpath = locationTitleXpath + "/following-sibling::input";
    public final String termsAndConditionsLabelXpath = registerPageXpath + "//label[text()='I agree to the ']";
    public final String registerButtonXpath = registerPageXpath + "//button[text()='Register']";

    public RegisterPage(WebDriver driver, Boolean visible) {
        super(driver);

        if (visible) {
            getElementByXpath(registerPageXpath);
        }
    }

    public void uploadPhoto(String photoFilePath) {
        javaScriptExecutor.executeScript("arguments[0].style.display='block';", getElementPresenceByXpath(photoInputXpath));

        String absolutePhotoFilePath = new File(photoFilePath).getAbsolutePath();
        typeOnElement(photoInputXpath, absolutePhotoFilePath);
    }

    public void enterName(String name) {
        typeOnElement(nameInputXpath, name);
    }

    public void enterUsername(String username) {
        typeOnElement(usernameInputXpath, username);
    }

    public void enterEmail(String email) {
        typeOnElement(emailInputXpath, email);
    }

    public void enterPassword(String password) {
        typeOnElement(passwordInputXpath, password);
    }

    public void enterPasswordConfirmation(String passwordConfirmation) {
        typeOnElement(passwordConfirmationInputXpath, passwordConfirmation);
    }

    public void selectLocation(String location) {
        typeOnElement(locationInputXpath, location);
        selectDropDownOption(location);
        waitForValueMatch(getElementByXpath(locationInputXpath), location);
    }

    public void clickTermsAndConditionsLabel() {
        javaScriptClickElement(termsAndConditionsLabelXpath);
    }

    public HomePage clickRegisterButton() {
        clickElement(registerButtonXpath);

        return new HomePage(this.driver, true);
    }
}
