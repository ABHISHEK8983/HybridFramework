package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage{
    public MyAccountPage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//h2[text()='My Account']")
    WebElement headingMsg;

    @FindBy(xpath="//div[@class='list-group']//a[text()='Logout']")
    WebElement logoutLink;

    public boolean isHeadingMessageDisplayed(){
        try{
            return (headingMsg.isDisplayed());
        }
        catch (Exception e){
            return false;
        }

    }
    public void clickLogoutLink(){
            logoutLink.click();
    }

}
