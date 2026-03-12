package testNG_Basics;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManger implements ITestListener {
	
	public ExtentSparkReporter sparkReport;
	public ExtentReports extent;
	public ExtentTest test;
	
	public void onStart(ITestContext context) {
		sparkReport = new ExtentSparkReporter(System.getProperty("user.dir")+"//reports//myreport.html");
		sparkReport.config().setDocumentTitle("Auto Report");
		sparkReport.config().setReportName("Functional Testing");
		sparkReport.config().setTheme(Theme.STANDARD);
		extent = new ExtentReports();
		extent.attachReporter(sparkReport);
		extent.setSystemInfo("ComputerName", "localhost");
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("TesterName", "Karthi");
		extent.setSystemInfo("BrowserName", "chrome");
		extent.setSystemInfo("OS", "Windows11");
	}

	public void onTestStart(ITestResult result) {
		test = extent.createTest(result.getName());
		test.log(Status.INFO, "Test Case is started: "+result.getName());
	}

	public void onTestSuccess(ITestResult result) {
		test = extent.createTest(result.getName());
		test.log(Status.PASS, "Test case passed is: "+result.getName());
	}

	public void onTestFailure(ITestResult result) {
		test = extent.createTest(result.getName());
		test.log(Status.FAIL, "Test Case Failed is: "+result.getName());
		test.log(Status.FAIL, "Test Case Failed Cause is: "+result.getThrowable());
	}

	public void onTestSkipped(ITestResult result) {
		test = extent.createTest(result.getName());
		test.log(Status.SKIP, "Test Cases skipped is: "+result.getName());
	}

	public void onFinish(ITestContext context) {
		extent.flush();
	}
}
