package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;

import java.io.File;

public class EditTourPage extends BasePage {

    public final String editTourPageXpath = "//div[@class='edit-tour-page']";
    public final String sideBarXpath = editTourPageXpath + "//div[@class='sidebar-edit']";
    public final String sideBarSectionXpath = sideBarXpath + "//a[text()='%s']";
    public final String listItemXpath = editTourPageXpath + "//li[@class='multiselect__element' and contains(., '%s')]";
    public final String titleInputXpath = editTourPageXpath + "//label[text()='Title']/following-sibling::div//input";
    public final String categoryDisplayXpath = editTourPageXpath + "//label[text()='Category']/following-sibling::div//div[@class='multiselect__tags']//span";
    public final String summaryInputXpath = editTourPageXpath + "//label[text()='Summary']/following-sibling::div//textarea";
    public final String includedInputXpath = editTourPageXpath + "//label[text()='Included']/following-sibling::div//textarea";
    public final String notIncludedInputXpath = editTourPageXpath + "//label[text()='Not included']/following-sibling::div//textarea";
    public final String cityInputXpath = editTourPageXpath + "//label[text()='City']/following-sibling::div//input";
    public final String photosInputXpath = editTourPageXpath + "//input[@id='upload_images']";
    public final String saveButtonXpath = editTourPageXpath + "//button[text()='Save']";
    public final String durationInputXpath = editTourPageXpath + "//label[text()='Duration']/following-sibling::div//input";
    public final String durationDropDownXpath = editTourPageXpath + "//label[text()='Duration']/following-sibling::div//div[@class='multiselect__select']";
    public final String difficultyDisplayXpath = editTourPageXpath + "//label[text()='Difficulty']/following-sibling::div//div[@class='multiselect__tags']//span";
    public final String priceInputXpath = editTourPageXpath + "//label[text()='Price']/following-sibling::div//input";
    public final String currencyDropDownXpath = priceInputXpath + "/following-sibling::div//div[@class='multiselect__select']";
    public final String priceTypeDropDownXpath = priceInputXpath + "/parent::div/following-sibling::div//div[@class='multiselect__select']";
    public final String availabilityInputXpath = editTourPageXpath + "//label[text()='Availability']/following-sibling::div//textarea";
    public final String qualificationInputXpath = editTourPageXpath + "//label[text()='What qualifies you to give this tour?']/following-sibling::div//textarea";
    public final String additionalInfoInputXpath = editTourPageXpath + "//label[text()='Additional info']/following-sibling::div//textarea";
    public final String cancellationInputXpath = editTourPageXpath + "//label[text()='Cancellation']/following-sibling::div//textarea";
    public final String meetupLocationInputXpath = editTourPageXpath + "//label[text()='Meetup Location']/following-sibling::div//input";
    public final String itineraryInputXpath = editTourPageXpath + "//label[text()='Itinerary']/following-sibling::div//textarea";
    public final String viewTourButtonXpath = editTourPageXpath + "//a[@class='btn-edit bg-blue' and text()='View Tour']";

    public EditTourPage(WebDriver driver, Boolean visible) {
        super(driver);

        if (visible) {
            getElementByXpath(editTourPageXpath);
        }
    }

    public void clickOnSection(String sectionName) {
        clickElement(String.format(sideBarSectionXpath, sectionName));
    }

    public void enterTitle(String title) {
        typeOnElement(titleInputXpath, title);
    }

    public void enterSummary(String summary) {
        typeOnElement(summaryInputXpath, summary);
    }

    public void enterIncluded(String included) {
        typeOnElement(includedInputXpath, included);
    }

    public void enterNotIncluded(String notIncluded) {
        typeOnElement(notIncludedInputXpath, notIncluded);
    }

    public void clickSaveButton() {
        clickElement(saveButtonXpath);
    }

    public void uploadPhotos(String relativePath) {
        javaScriptExecutor.executeScript("arguments[0].style.display='block';", getElementPresenceByXpath(photosInputXpath));

        String absolutePath = new File(relativePath).getAbsolutePath();
        typeOnElement(photosInputXpath, absolutePath);
    }

    public void enterDurationValue(String duration) {
        typeOnElement(durationInputXpath, duration);
    }

    public void selectDurationType(String duration) {
        clickElement(durationDropDownXpath);
        clickElement(String.format(listItemXpath, duration));
    }

    public void enterPriceValue(String price) {
        typeOnElement(priceInputXpath, price);
    }

    public void selectCurrency(String currency) {
        clickElement(currencyDropDownXpath);
        clickElement(String.format(listItemXpath, currency));
    }

    public void selectPriceType(String priceType) {
        clickElement(priceTypeDropDownXpath);
        clickElement(String.format(listItemXpath, priceType));
    }

    public void enterAvailability(String availability) {
        typeOnElement(availabilityInputXpath, availability);
    }

    public void enterQualification(String qualification) {
        typeOnElement(qualificationInputXpath, qualification);
    }

    public void enterAdditionalInfo(String additionalInfo) {
        typeOnElement(additionalInfoInputXpath, additionalInfo);
    }

    public void enterCancellation(String cancellation) {
        typeOnElement(cancellationInputXpath, cancellation);
    }

    public void selectMeetupLocation(String meetupLocation) {
        typeOnElement(meetupLocationInputXpath, meetupLocation);
        selectDropDownOption(meetupLocation);
    }

    public void enterItinerary(String itinerary) {
        typeOnElement(itineraryInputXpath, itinerary);
    }

    public void clickViewTourButton() {
        clickElement(viewTourButtonXpath);
    }
}
