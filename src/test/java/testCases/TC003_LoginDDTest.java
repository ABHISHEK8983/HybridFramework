package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

import java.sql.SQLException;

public class TC003_LoginDDTest extends BaseClass {

    @Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class,groups="DataDriven")
    public void verify_login_DDT(String username, String password,String expectedResult)  {

        try {
            logger.info("*******Test case TC003_LoginDDTest Started*******");
            HomePage homePage = new HomePage(getDriver());
            LoginPage loginPage=new LoginPage(getDriver());
            MyAccountPage myAccountPage=new MyAccountPage(getDriver());
            homePage.clickMyAccountLink();
            logger.info("*******Clicked on My Account*******");
            homePage.clickLoginLink();
            logger.info("*******Clicked on Login*******");

            logger.info("*******Providing Customer details*******");
            loginPage.setEmail(username);
            loginPage.setPassword(password);
            loginPage.clickLogin();
            logger.info("*******Validating Assertion *******");
            boolean logPage=myAccountPage.isHeadingMessageDisplayed();

            if(expectedResult.equalsIgnoreCase("Valid")){
                if(logPage==true) {
                    myAccountPage.clickLogoutLink();
                    Assert.assertTrue(true);

                }
                else{
                    Assert.assertTrue(false);
                }
            }
            else if (expectedResult.equalsIgnoreCase("Invalid")) {
                if(logPage==true) {
                    myAccountPage.clickLogoutLink();
                    Assert.assertTrue(false);
                }
                else {
                    Assert.assertTrue(true);
                }
            }


        }
        catch (Exception e) {
            Assert.fail(e.getMessage());
        }
        logger.info("*******Test case TC003_LoginDDTest End*******");
    }


}
