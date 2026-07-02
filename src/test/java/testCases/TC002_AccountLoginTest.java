package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_AccountLoginTest extends BaseClass {

    @Test(groups = {"Sanity","Master"})
    public void verify_account_login() {

        try {
            logger.info("*******Test case TC002_AccountLoginTest Started*******");
            HomePage homePage = new HomePage(getDriver());
            LoginPage loginPage=new LoginPage(getDriver());
            MyAccountPage myAccountPage=new MyAccountPage(getDriver());
            homePage.clickMyAccountLink();
            logger.info("*******Clicked on My Account*******");
            homePage.clickLoginLink();
            logger.info("*******Clicked on Login*******");
            logger.info("*******Providing Customer details*******");
            loginPage.setEmail(prop.getProperty("email"));
            loginPage.setPassword(prop.getProperty("password"));
            loginPage.clickLogin();
            logger.info("*******Validating Assertion *******");
            boolean logPage=myAccountPage.isHeadingMessageDisplayed();
            Assert.assertEquals(logPage,true,"Login Failed");
            myAccountPage.clickLogoutLink();
        }
        catch (Exception e) {
            Assert.fail(e.getMessage());
        }
        logger.info("*******Test case TC002_AccountLoginTestt End*******");
    }


}
