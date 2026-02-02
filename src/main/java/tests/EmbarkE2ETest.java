//package tests;
//
//import base.BaseTest;
//import org.testng.annotations.Listeners;
//import org.testng.annotations.Test;
//
//import pages.*;
//
//import utils.*;
//
//import java.io.IOException;
//
//@Listeners(utils.ExtentListener.class)
//public class EmbarkE2ETest extends BaseTest {
//
//    @Test
//    public void sampleTest() throws IOException {
//        HomePage homePage = new HomePage(this.driver, true);
//
//        LoggerUtils.attachScreenshot(this.driver, "homePageScreenshot");
//
//        RegisterPage registerPage = homePage.clickRegisterButton();
//
//        LoggerUtils.attachScreenshot(this.driver, "registrationPageScreenshot");
//
//        registerPage.uploadPhoto("src/test/resources/testData/uploadPhoto.png");
//
//        String name = RandomUtils.randomString(6);
//        String username = RandomUtils.randomAlphaNumeric(10);
//        String email = RandomUtils.randomAlphaNumeric(6) + "@test.com";
//        String password = RandomUtils.randomAlphaNumeric(12);
//
//        registerPage.selectLocation("Vadodara");  //Manually press BACKSPACE as dropdown does not appear in automation
//        registerPage.enterName(name);
//        registerPage.enterUsername(username);
//        registerPage.enterEmail(email);
//        registerPage.enterPassword(password);
//        registerPage.enterPasswordConfirmation(password);
//        registerPage.clickTermsAndConditionsLabel();
//
//        homePage = registerPage.clickRegisterButton();
//        homePage.setUser(name);
//        homePage.getElementByXpath(String.format(homePage.userAccountButtonXpath, homePage.user));
//
//        HostAnAdventurePage hostAnAdventurePage = homePage.clickHostAnAdventureButton();
//
//        LoggerUtils.attachScreenshot(this.driver, "hostAnAdventurePageScreenshot");
//
//        HostAdventureData hostAdventureData = ExcelUtils.getHostAdventureData(1);
//
//        hostAnAdventurePage.selectCity(hostAdventureData.city);
//        hostAnAdventurePage.selectCategory(hostAdventureData.category);
//        hostAnAdventurePage.selectDifficulty(hostAdventureData.difficulty);
//        hostAnAdventurePage.clickNextButton(false);
//
//        String expectedErrorMessage = "The group size min field is required.";
//        LoggerUtils.verifyElementExists(hostAnAdventurePage.getElementsByXpath(hostAnAdventurePage.getErrorMessageXpath(expectedErrorMessage)),
//                expectedErrorMessage + " error message must appear if Min Group Size value is not entered");
//
//        expectedErrorMessage = "The group size max field is required.";
//        LoggerUtils.verifyElementExists(hostAnAdventurePage.getElementsByXpath(hostAnAdventurePage.getErrorMessageXpath(expectedErrorMessage)),
//                expectedErrorMessage + " error message must appear if Max Group Size value is not entered");
//
//        hostAnAdventurePage.enterMinGroupSize(hostAdventureData.minGroupSize);
//        hostAnAdventurePage.enterMaxGroupSize(hostAdventureData.maxGroupSize);
//
//        EditTourPage editTourPage = hostAnAdventurePage.clickNextButton(true);
//
//        LoggerUtils.attachScreenshot(this.driver, "editTourPageScreenshot");
//
//        editTourPage.waitForInternalText(editTourPage.categoryDisplayXpath, hostAdventureData.category);
//        editTourPage.enterTitle(hostAdventureData.title);
//        editTourPage.enterSummary(hostAdventureData.summary);
//        editTourPage.enterIncluded(hostAdventureData.included);
//        editTourPage.enterNotIncluded(hostAdventureData.notIncluded);
//        editTourPage.clickSaveButton();
//
//        editTourPage.waitForValueMatch(editTourPage.getElementByXpath(editTourPage.cityInputXpath), hostAdventureData.city);
//        editTourPage.clickSaveButton();
//
//        editTourPage.uploadPhotos(hostAdventureData.photo);
//        editTourPage.clickSaveButton();
//
//        editTourPage.waitForInternalText(editTourPage.difficultyDisplayXpath, hostAdventureData.difficulty);
//        editTourPage.enterDurationValue(hostAdventureData.durationValue);
//        editTourPage.selectDurationType(hostAdventureData.durationType);
//        editTourPage.selectCurrency(hostAdventureData.currency);
//        editTourPage.selectPriceType(hostAdventureData.priceType);
//        editTourPage.enterAvailability(hostAdventureData.availability);
//        editTourPage.enterQualification(hostAdventureData.qualification);
//        editTourPage.enterAdditionalInfo(hostAdventureData.additionalInfo);
//        editTourPage.enterCancellation(hostAdventureData.cancellation);
//        editTourPage.enterPriceValue(hostAdventureData.priceValue);
//        editTourPage.clickSaveButton();
//
//        editTourPage.selectMeetupLocation(hostAdventureData.meetupLocation);
//
//        try {
//            Thread.sleep(5000);
//        } catch (Exception e) {
//            LoggerUtils.debug(e.toString());
//        }
//
//        editTourPage.enterItinerary(hostAdventureData.itinerary);
//        editTourPage.clickSaveButton();
//
//        String expectedNotification = "Tour updated successfully";
//        LoggerUtils.verifyElementExists(hostAnAdventurePage.getElementsByXpath(hostAnAdventurePage.getNotificationMessageXpath(expectedNotification)),
//                expectedNotification + " success message must appear after saving tour details");
//
//        editTourPage.clickOnSection("Overview");
//
//        String currentWindowHandle = editTourPage.getCurrentWindowHandle();
//
//        editTourPage.clickViewTourButton();
//        editTourPage.switchToNewWindow(currentWindowHandle);
//
//        ViewTourPage viewTourPage = new ViewTourPage(this.driver, true);
//
//        LoggerUtils.attachScreenshot(this.driver, "viewTourPageScreenshot");
//
//        LoggerUtils.compareTextIgnoreCase(hostAdventureData.title, viewTourPage.getElementText(viewTourPage.titleDisplayXpath),
//                "Tour Title must be " + hostAdventureData.title);
//        LoggerUtils.compareTextIgnoreCase(hostAdventureData.availability, viewTourPage.getElementText(viewTourPage.availabilityDisplayXpath),
//                "Tour Availability must be " + hostAdventureData.availability);
//        LoggerUtils.compareTextIgnoreCase(hostAdventureData.qualification, viewTourPage.getElementText(viewTourPage.qualificationDisplayXpath),
//                "Tour Host Experience must be " + hostAdventureData.qualification);
//        LoggerUtils.compareTextIgnoreCase(hostAdventureData.additionalInfo, viewTourPage.getElementText(viewTourPage.additionalInfoDisplayXpath),
//                "Tour Additional Info must be " + hostAdventureData.additionalInfo);
//
//        viewTourPage.clickSaveToWishlistButton();
//
//        driver.close();
//
//        editTourPage.switchToWindow(currentWindowHandle);
//
//        homePage.userAccountButton();
//
//        WishListPage wishListPage = homePage.wishlistButton();
//
//        LoggerUtils.attachScreenshot(this.driver, "wishListPageScreenshot");
//
//        LoggerUtils.verifyElementExists(wishListPage.getElementsByXpath(String.format(wishListPage.tourCardXpath, hostAdventureData.title)),
//                hostAdventureData.title + " tour must be added to wish list");
//
//        homePage.clickLogoutButton();
//
//        LoggerUtils.verifyElementDisappears(homePage.waitForElementToDisappear(String.format(homePage.userAccountButtonXpath, name)),
//                homePage.user + " user must be logged out");
//    }
//}
