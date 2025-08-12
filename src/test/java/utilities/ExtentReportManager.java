package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import TestBase.BaseClass;


public class ExtentReportManager implements ITestListener {
	
	public ExtentSparkReporter sparkReporter;
	public ExtentReports extent;
	public ExtentTest test;
	String repName;
	@Override
	public void onStart(ITestContext context) {
		
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		
		repName="Test-Report-"+timeStamp+".html";
		
		sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir")+"/reports/"+repName);
	    sparkReporter.config().setDocumentTitle("Automation Report");
	    sparkReporter.config().setReportName("Functional Testing");
	    sparkReporter.config().setTheme(Theme.DARK);
	    
	    extent=new ExtentReports();
	    extent.attachReporter(sparkReporter);
	    
	    extent.setSystemInfo("Computer Name", "HP laptop");
	    extent.setSystemInfo("Module", "Admin");
	    extent.setSystemInfo("Sub Module", "customer");
	    extent.setSystemInfo("User Name", System.getProperty("user.name"));
	    extent.setSystemInfo("Environment", "QA");
	    extent.setSystemInfo("Operating System", context.getCurrentXmlTest().getParameter("os"));
	    extent.setSystemInfo("Browser name", context.getCurrentXmlTest().getParameter("browser"));
	    
	    List<String> includedGroups=context.getCurrentXmlTest().getIncludedGroups();
	    if(!includedGroups.isEmpty()) {
	    	extent.setSystemInfo("Groups",includedGroups.toString());
	    }
	}
	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("On Start 2");
	  }
	@Override
	public void onTestSuccess(ITestResult result) {
		test=extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.PASS ,"Test case Passed is : "+result.getName());
	}

	@Override
	public void onTestFailure(ITestResult result) {
		test=extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.FAIL ,result.getName()+"Got Failed");	
		
		test.log(Status.INFO ,result.getThrowable().getMessage());	 
		try {
			String imgPath=new BaseClass().captureScreen(result.getName());
			test.addScreenCaptureFromPath(imgPath);
		}catch(IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test=extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.SKIP ,result.getName()+"got Skipped");
		test.log(Status.INFO ,result.getThrowable().getMessage());
	  }
	@Override
	public void onFinish(ITestContext context) {
	    extent.flush();
	    
	    String pathOfExtentReport=System.getProperty("user.dir")+"/reports/"+repName;
	    File file=new File(pathOfExtentReport);
	    
	    try {
	    	Desktop.getDesktop().browse(file.toURI());
	    }catch(IOException e) {
	    	e.printStackTrace();
	    }
	    
	    
	}


}
