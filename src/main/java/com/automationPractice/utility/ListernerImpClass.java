package com.automationPractice.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.openqa.selenium.io.FileHandler;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.automationPractice.BaseClasses.BaseClass;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListernerImpClass implements ITestListener ,ISuiteListener{

	public ExtentSparkReporter spark;
	public ExtentReports report;
	public static ThreadLocal<ExtentTest> test=new ThreadLocal<ExtentTest>();
	
	@Override
	public void onStart(ISuite suite) {
		spark=new ExtentSparkReporter("file path");
		spark.config().setTheme(Theme.DARK);
		spark.config().setReportName("Automation Practice");
		spark.config().setReportName("Ravi");
		
		report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("Report name", "Automation Practice");
		report.setSystemInfo("Platform", "Window");
		report.setSystemInfo("Environment", "QA");
	}
	
	@Override
	public void onTestStart(ITestResult result) {
		String mname=result.getMethod().getMethodName();
		test.get().log(Status.INFO, mname+"Test started");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String mname=result.getMethod().getMethodName();
		test.get().log(Status.PASS, mname+"Test Pass");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		try {
			//FileInputStream fis= new FileInputStream("");
			
			TakesScreenshot ts=(TakesScreenshot)BaseClass.wdriver.get();
			File src= ts.getScreenshotAs(OutputType.FILE);
			File loc=new File("path");
			FileHandler.copy(src, loc);
			String path=loc.getAbsolutePath();
			test.get().addScreenCaptureFromPath(path);
			
			test.get().log(Status.FAIL, result.getThrowable()+"Failed Testcase");
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String mname=result.getMethod().getMethodName();
		test.get().log(Status.SKIP, "Test skipped");
	}

	@Override
	public void onStart(ITestContext context) {
	
	}

	@Override
	public void onFinish(ITestContext context) {
		
	}

	@Override
	public void onFinish(ISuite suite) {
		report.flush();
	}
	
}
