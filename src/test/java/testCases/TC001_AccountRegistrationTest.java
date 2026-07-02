package testCases;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {

    @Test(groups = {"Regression","Master"})
    public void verify_account_registration() {

        try {
            logger.info("*******Test case TC001_AccountRegistrationTest Started*******");
            HomePage homePage = new HomePage(getDriver());
            AccountRegistrationPage accountRegistrationPage = new AccountRegistrationPage(getDriver());
            homePage.clickMyAccountLink();
            logger.info("*******Clicked on My Account*******");
            homePage.clickRegisterLink();
            logger.info("*******Clicked on Register*******");

            logger.info("*******Providing Customer details*******");
            accountRegistrationPage.setFirstName(randomString().toUpperCase());
            accountRegistrationPage.setLastName(randomString().toUpperCase());
            accountRegistrationPage.setEmail(randomString()+"@openmail.com");
            accountRegistrationPage.setTelephone(randomNumber());
            String password=randomAlphanumeric();
            accountRegistrationPage.setPassword(password);
            accountRegistrationPage.setConfirmPassword(password);
            accountRegistrationPage.clickPrivacyPolicy();
            accountRegistrationPage.clickContinue();
            logger.info("*******Validating Assertion *******");
            String confMessage = accountRegistrationPage.getConfirmationMessage();
            Assert.assertEquals(confMessage, "Your Account Has Been Created!");
        } catch (Exception e) {
                logger.error("Test case failed");
                logger.debug("Debug logs");
                Assert.fail(e.getMessage());
        }
        logger.info("*******Test case TC001_AccountRegistrationTest End*******");
    }


}
