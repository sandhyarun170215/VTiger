package genericUtility;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenersImplimentation implements ITestListener{
	
	ExtentReports reports;
	ExtentTest test;
	JavaUtility jUtil = new JavaUtility();
	String dateTimeStamp = jUtil.getCalenderDetails("dd-MM-YYYY hh-mm-ss");
	
	@Override
	public void onTestStart(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName+"On Test Start executed");
		
		Reporter.log(methodName+"On Test Start executed");
		
		//Creating a field in the Extent Report with the test method name
		test = reports.createTest(methodName);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName+"On Test Success executed"); 
		
		Reporter.log(methodName+"On Test Success executed"); //for report(testNG) in "test output"
		//Logging Test method status in Extent Report
		test.log(Status.PASS, methodName+"Successfully executed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName+"On Test Failure executed");
		
		Reporter.log(methodName+"On Test Failure executed");
		
		//Logging Test method status in Extent Report when failed
		test.log(Status.FAIL, methodName+"Failed");
		test.log(Status.INFO, result.getThrowable());
		
		//CAPTURING SCREENSHOT
		//JavaUtility jUtil = new JavaUtility();
		//String dateTimeStamp = jUtil.getCalenderDetails("dd-MM-YYYY hh-mm-ss");  //we are make it as global for every method
		//String screenshotName = methodName+dateTimeStamp;  //we are make it as global for every method
		
		String screenshotName = methodName+dateTimeStamp;
		SeleniumUtility sUtil = new SeleniumUtility();
		try
		{
			String path = sUtil.captureWebpageScreenShot(BaseClass.sDriver, screenshotName);
			test.addScreenCaptureFromPath(path);
		}catch(IOException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName+"On Test Skipped executed");
		
		Reporter.log(methodName+"On Test Skipped executed");
		//Logging Test method status in Extent Report when skipped
		test.log(Status.SKIP, methodName+"Skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		 
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		 
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("On Start executed");
		
		//Configuration of Extent Reports
		ExtentSparkReporter reporter = new ExtentSparkReporter(".\\Extent Reports\\report-"+dateTimeStamp+".html");
		reporter.config().setDocumentTitle("Testing Reports");
		reporter.config().setReportName("VTiger Report");
		reporter.config().setTheme(Theme.STANDARD);
		
		//Generate an empty report
		reports = new ExtentReports();
		reports.attachReporter(reporter);
		reports.setSystemInfo("Base URL", "http://localhost:8888/");
		reports.setSystemInfo("Base Browser", "Chrome");
		reports.setSystemInfo("Base Platform", "Windows");
		reports.setSystemInfo("Test Engineer", "Rajat");
		
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("On Finish executed");
		//Flush out the report
		reports.flush();
	}
	
}
