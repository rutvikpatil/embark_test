package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;

public class WishListPage extends BasePage {

    public final String tourCardXpath = "//div[@class='card' and contains(., '%s')]";

    public WishListPage(WebDriver driver, Boolean visible) {
        super(driver);

        if (visible) {
            getElementByXpath("//div[@class='content-account-page' and contains(., 'Wish list tours')]");
        }
    }
}
