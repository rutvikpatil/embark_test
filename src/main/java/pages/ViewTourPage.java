package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;

public class ViewTourPage extends BasePage {

    public final String titleDisplayXpath = "//div[@class='tour-quick-sum']//h3";
    public final String availabilityDisplayXpath = "//div[@class='tour-availability']//div[@class='content']";
    public final String qualificationDisplayXpath = "//div[@class='tour-qualifications']//div[@class='content']";
    public final String additionalInfoDisplayXpath = "//div[@class='tour-additional']//div[@class='content']";
    public final String saveToWishlistButtonXpath = "//div[@title='Save to Wish List']";

    public ViewTourPage(WebDriver driver, Boolean visible) {
        super(driver);

        if (visible) {
            getElementByXpath("//section[@id='tour-bg']");
        }
    }

    public void clickSaveToWishlistButton() {
        clickElement(saveToWishlistButtonXpath);
    }
}
