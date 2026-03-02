package testBase;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

public class BaseClass {

    public static WebDriver driver;
    public Logger logger;
    public Properties prop;
    @Parameters({"OS","browser"})
    @BeforeClass(groups = {"Sanity","Regression","Master"})
    public void setup(String OS, String browser) throws MalformedURLException {

        try {
            FileInputStream fis = new FileInputStream(".//src//test//resources//config.properties");
            prop = new Properties();
            prop.load(fis);
        }
         catch (IOException e) {
            throw new RuntimeException(e);
        }

        logger= LogManager.getLogger(this.getClass());
        if (prop.getProperty("execution_env").equalsIgnoreCase("remote")){
            DesiredCapabilities caps = new DesiredCapabilities();

            if(OS.equalsIgnoreCase("Windows")){
                caps.setPlatform(Platform.WIN11);
            } else if (OS.equalsIgnoreCase("Mac")) {
                caps.setPlatform(Platform.MAC);
            }else if (OS.equalsIgnoreCase("Linux")) {
                caps.setPlatform(Platform.LINUX);
            }
            else{
                System.out.println("OS not supported. Please choose Windows or Mac.");
                return;
            }

            switch (browser.toLowerCase())
            {
                case "chrome":  caps.setBrowserName("chrome");break;
                case "edge":     caps.setBrowserName("MicrosoftEdge");break;
                case "firefox":     caps.setBrowserName("firefox");break;
                case "chromium":     caps.setBrowserName("chromium");break;
                default:         System.out.println("Browser not supported. Please choose Chrome, Edge, or Firefox."); return;
            }
            driver=new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), caps);

        }
        if (prop.getProperty("execution_env").equalsIgnoreCase("local")) {
            switch (browser.toLowerCase()) {
                case "chrome":
                    ChromeOptions options = new ChromeOptions();
                    options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
                    driver = new ChromeDriver(options);
                    break;
                case "edge":
                    driver = new EdgeDriver();
                    break;
                case "firefox":
                    driver = new FirefoxDriver();
                    break;
                case "safari":
                    driver = new SafariDriver();
                    break;
                default:
                    System.out.println("Browser not supported. Please choose Chrome, Edge, or Firefox.");
                    return;
            }
        }

        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(prop.getProperty("url"));
        driver.manage().window().maximize();
    }

    @AfterClass(groups = {"Sanity","Regression","Master"})
    public void tearDown() {
        driver.quit();
    }

    public String randomString(){
        String genearatedString= RandomStringUtils.randomAlphabetic(10);
        return genearatedString;
    }
    public String randomNumber(){
        String genearatedNumber=RandomStringUtils.randomNumeric(10);
        return genearatedNumber;
    }
    public String randomAlphanumeric(){
        String genearatedString= RandomStringUtils.randomAlphabetic(10);
        String genearatedNumber=RandomStringUtils.randomNumeric(10);
        return (genearatedString+genearatedNumber);
    }

    public String captureScreen(String name) {

        String timeStamp=new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        TakesScreenshot takesScreenshot= (TakesScreenshot) driver;
        File srcFile=takesScreenshot.getScreenshotAs(OutputType.FILE);
        String destFilePath=System.getProperty("user.dir")+"/screenshots/"+name+"_"+timeStamp+".png";
        File destFile=new File(destFilePath);
        srcFile.renameTo(destFile);
        return destFilePath;
    }
}
