package api.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.text.SimpleDateFormat;

public class ExtentReportManager implements ITestListener {

    public ExtentSparkReporter extentSparkReporter;
    public ExtentReports extentReports;
    public ExtentTest test;

    String repName;

    @Override
    public void onStart(ITestContext context) {
        String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new java.util.Date());
        repName = "Test-Report-" + timestamp + ".html";
        extentSparkReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "/reports/" + repName);
        extentSparkReporter.config().setReportName("API Test Automation Report");
        extentSparkReporter.config().setDocumentTitle("API Test Automation");
        extentSparkReporter.config().setTheme(com.aventstack.extentreports.reporter.configuration.Theme.STANDARD);
        extentReports = new ExtentReports();
        extentReports.attachReporter(extentSparkReporter);
        extentReports.setSystemInfo("Application", "Pet Store Users API");
        extentReports.setSystemInfo("Environment", "QA");
        extentReports.setSystemInfo("User", System.getProperty("user.name"));
        extentReports.setSystemInfo("Operating System", System.getProperty("os.name"));
        extentReports.setSystemInfo("User", "Shashank Goyal");
    }
    public void onTestSuccess(ITestResult result) {
        test = extentReports.createTest(result.getName());
        test.assignCategory(result.getMethod().getGroups());
        test.createNode(result.getName());
        test.log(Status.PASS, "Test Passed: " + result.getName());
    }
    public void onTestFailure(ITestResult result) {
        test = extentReports.createTest(result.getName());
        test.assignCategory(result.getMethod().getGroups());
        test.createNode(result.getName());
        test.log(Status.FAIL, "Test Failed: " + result.getName());
        test.log(Status.FAIL, result.getThrowable().getMessage());
    }
    public void onTestSkipped(ITestResult result) {
        test = extentReports.createTest(result.getName());
        test.assignCategory(result.getMethod().getGroups());
        test.createNode(result.getName());
        test.log(Status.SKIP, "Test Skipped: " + result.getName());
        test.log(Status.FAIL, result.getThrowable().getMessage());
    }
    public void onFinish(ITestContext context) {
        extentReports.flush();
    }
}
