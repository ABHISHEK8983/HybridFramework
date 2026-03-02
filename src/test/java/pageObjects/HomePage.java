package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

    public HomePage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//span[text()='My Account']")
     WebElement myAccountLink;
    @FindBy(xpath = "//li/a[text()='Register']")
     WebElement registerLink;
    @FindBy(xpath = "//li/a[text()='Login']")
    public WebElement loginLink;

    public void clickMyAccountLink(){
        myAccountLink.click();
    }
    public void clickRegisterLink(){
        registerLink.click();
    }
    public void clickLoginLink(){
        loginLink.click();
    }

}
