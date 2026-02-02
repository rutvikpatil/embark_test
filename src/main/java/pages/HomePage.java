package pages;

import lombok.Setter;
import org.openqa.selenium.WebDriver;

import base.BasePage;


public class HomePage extends BasePage {

    public final String homePageXpath = "//div[@id='embark_app']";
    public final String registerButtonXpath = homePageXpath + "//div[@class='menu-item' and contains(., 'Register')]";
    public final String hostAnAdventureButtonXpath = homePageXpath + "//div[@class='host-an-adventure']";
    public final String userAccountButtonXpath = "//div[@id='navExplore']//button[contains(., '%s')]";
    public final String wishlistButtonXpath = "//a[contains(., 'Wish List')]";
    public final String logoutButtonXpath = "//ul[@class='navPull shd']//li[contains(., 'Logout')]";
    @Setter
    public String user;

    public HomePage(WebDriver driver, Boolean visible) {
        super(driver);

        if (visible) {
            getElementByXpath(homePageXpath);
        }
    }

    public RegisterPage clickRegisterButton() {
        clickElement(registerButtonXpath);

        return new RegisterPage(driver, true);
    }

    public HostAnAdventurePage clickHostAnAdventureButton() {
        clickElement(hostAnAdventureButtonXpath);

        return new HostAnAdventurePage(driver, true);
    }

    public void userAccountButton() {
        clickElement(String.format(userAccountButtonXpath, this.user));
    }

    public WishListPage wishlistButton() {
        clickElement(wishlistButtonXpath);
        return new WishListPage(this.driver, true);
    }

    public void clickLogoutButton() {
        clickElement(logoutButtonXpath);
    }

}
