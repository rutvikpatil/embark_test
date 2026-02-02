package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.EditTourPage;
import java.util.List;

public class HostAnAdventurePage extends BasePage {

    public final String hostAnAdventurePageXpath = "//div[contains(@class, 'account-page') and contains(., 'Host an adventure')]";
    public final String categoryDropDownXpath = hostAnAdventurePageXpath + "//label[text()='Category']/following-sibling::div//div[@class='multiselect__select']";
    public final String difficultyDropDownXpath = hostAnAdventurePageXpath + "//label[text()='Difficulty']/following-sibling::div//div[@class='multiselect__select']";
    public final String listItemXpath = hostAnAdventurePageXpath + "//li[@class='multiselect__element' and contains(., '%s')]";
    public final String cityInputXpath = hostAnAdventurePageXpath + "//label[text()='City']/following-sibling::div//input";
    public final String minGroupSizeInputXpath = hostAnAdventurePageXpath + "//input[@placeholder='Min']";
    public final String maxGroupSizeInputXpath = hostAnAdventurePageXpath + "//input[@placeholder='Max']";
    public final String nextButtonXpath = hostAnAdventurePageXpath + "//button[text()='Next']";

    public HostAnAdventurePage(WebDriver driver, Boolean visible) {
        super(driver);

        if (visible) {
            getElementByXpath(hostAnAdventurePageXpath);
        }
    }

    public void selectCategory(String category) {
        clickElement(categoryDropDownXpath);
        clickElement(String.format(listItemXpath, category));
    }

    public void selectDifficulty(String category) {
        clickElement(difficultyDropDownXpath);
        clickElement(String.format(listItemXpath, category));
    }

    public void selectCity(String city) {
        typeOnElement(cityInputXpath, city);
        selectDropDownOption(city);
    }

    public void enterMinGroupSize(String minGroupSize) {
        typeOnElement(minGroupSizeInputXpath, minGroupSize);
    }

    public void enterMaxGroupSize(String maxGroupSize) {
        typeOnElement(maxGroupSizeInputXpath, maxGroupSize);
    }

    public EditTourPage clickNextButton(Boolean editTourPageVisible) {
        clickElement(nextButtonXpath);

        if (editTourPageVisible){
            return new EditTourPage(this.driver, true);
        } else {
            return null;
        }
    }
}
