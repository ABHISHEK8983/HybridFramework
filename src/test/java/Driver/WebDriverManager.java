package Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverManager {

    private static volatile WebDriverManager INSTANCE;
    private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    private WebDriverManager(){}

    private void initDriver(String browser){
        switch (browser){
            case "chrome":
                ChromeOptions options = new ChromeOptions();
                options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
                tlDriver.set(new ChromeDriver(options));
                break;
            case "firefox":
                tlDriver.set(new FirefoxDriver());
                break;
            case "edge":
                tlDriver.set(new EdgeDriver());
                break;
        }
    }
    public static WebDriverManager getInstance(String browser){
        if (INSTANCE == null){
            synchronized (WebDriverManager.class){
                if (INSTANCE == null){
                    INSTANCE = new WebDriverManager();
                }
            }
        }
        if(tlDriver.get() == null){
            INSTANCE.initDriver(browser);
        }
        return INSTANCE;
    }

    public WebDriver getDriver(){
        return tlDriver.get();
    }

    public static void quitBrowser(){
        if (tlDriver.get() != null){
            tlDriver.get().quit();
            tlDriver.remove();
        }
    }


}
