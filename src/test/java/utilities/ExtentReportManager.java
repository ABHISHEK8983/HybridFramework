package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import testBase.BaseClass;
import java.awt.*;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class ExtentReportManager implements ITestListener {
     String repName;
     public ExtentReports extent;
     public ExtentSparkReporter sparkReporter;
     public ExtentTest test;

    @Override
    public void onStart(ITestContext testContext) {
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        repName = "Test-Report-" + timeStamp + ".html";
        String reportDir = System.getProperty("user.dir") + File.separator + "reports";
        String reportPath = reportDir + File.separator + repName;
        sparkReporter = new ExtentSparkReporter(reportPath);
        sparkReporter.config().setDocumentTitle("OpenCart Automation Report");
        sparkReporter.config().setReportName("Functional Test Report");
        sparkReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Application", "OpenCart");
        extent.setSystemInfo("Module", "Customer");
        extent.setSystemInfo("Sub Module", "Registration and Login");
        extent.setSystemInfo("User Name", System.getProperty("user.name"));
        String os = testContext.getCurrentXmlTest().getParameter("OS");
        String browser = testContext.getCurrentXmlTest().getParameter("browser");
        extent.setSystemInfo("Operating System", os);
        extent.setSystemInfo("Browser", browser);
        List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups();
        if (!includedGroups.isEmpty()) {
            extent.setSystemInfo("Included Groups", includedGroups.toString());
        }
    }

    @Override
    public void onTestSuccess(ITestResult result){
        test=extent.createTest(result.getTestClass().getName());
        test.assignCategory(result.getMethod().getGroups());
        test.log(Status.PASS, " Passed");
    }

    @Override
    public void onTestFailure(ITestResult result){
        test=extent.createTest(result.getTestClass().getName());
        test.assignCategory(result.getMethod().getGroups());
        test.log(Status.FAIL,result.getName()+" Failed");
        Throwable t = result.getThrowable();
        test.log(Status.INFO, t == null ? "No exception available" : t.getMessage());

        try {
            String imgPath=new BaseClass().captureScreen(result.getName());
            test.addScreenCaptureFromPath(imgPath);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result){
        test=extent.createTest(result.getTestClass().getName());
        test.assignCategory(result.getMethod().getGroups());
        test.log(Status.SKIP,result.getName()+" Skipped");
        Throwable t = result.getThrowable();
        test.log(Status.INFO, t == null ? "No exception available" : t.getMessage());
    }

    @Override
    public void onFinish(ITestContext testContext){
        if (extent != null) {
            extent.flush();
        }
        String extentReportPath=System.getProperty("user.dir")+File.separator+"reports"+File.separator+repName;
        File extentReportFile = new File(extentReportPath);
        try{
            // Prefer Desktop API when supported
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(extentReportFile.toURI());
            } else {
                // Fallback for macOS 'open' command
                String osName = System.getProperty("os.name").toLowerCase();
                if (osName.contains("mac")) {
                    Runtime.getRuntime().exec(new String[]{"open", extentReportFile.getAbsolutePath()});
                }
                // On Linux/CI do nothing - avoid attempting to open a browser in headless environments
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }






}
