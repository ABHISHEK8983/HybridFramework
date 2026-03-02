package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AccountRegistrationPage extends BasePage {

    public AccountRegistrationPage(WebDriver driver) {
        super(driver);
    }
    @FindBy(xpath = "//input[@id='input-firstname']")
    WebElement firstName;
    @FindBy(xpath = "//input[@id='input-lastname']")
    WebElement lastName;
    @FindBy(xpath = "//input[@id='input-email']")
    WebElement email;
    @FindBy(xpath = "//input[@id='input-telephone']")
    WebElement telephone;
    @FindBy(xpath = "//input[@id='input-password']")
    WebElement password;
    @FindBy(xpath = "//input[@id='input-confirm']")
    WebElement confirmPassword;
    @FindBy(xpath = "//input[@name='agree']")
    WebElement privacyPolicy;
    @FindBy(xpath = "//input[@value='Continue']")
     WebElement continueButton;
    @FindBy(xpath = "//h1[text()='Your Account Has Been Created!']")
     WebElement confirmationMessage;

    public void setFirstName(String fname) {
        firstName.sendKeys(fname);
    }
    public  void setLastName(String lname) {
        lastName.sendKeys(lname);
    }
    public void setEmail(String emailId) {
        email.sendKeys(emailId);
    }
    public void setTelephone(String tel) {
            telephone.sendKeys(tel);
    }
    public void setPassword(String pwd) {
        password.sendKeys(pwd);
    }
    public  void setConfirmPassword(String pwd) {
        confirmPassword.sendKeys(pwd);
    }
    public void clickPrivacyPolicy() {
        privacyPolicy.click();
    }
    public void clickContinue() {
        continueButton.click();
    }
    public String getConfirmationMessage() {
        try {
            return confirmationMessage.getText();
        } catch (Exception e) {
            return e.getMessage();
        }
    }


}