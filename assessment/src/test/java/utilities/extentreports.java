package utilities;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;

public class extentreports {
	public static ExtentReports extent;
	public static ExtentTest logger;
	@BeforeSuite
	public void beforesuite()
	{
		extent=new ExtentReports("C:\\selenium\\selenium\\maven_testng_cucumber\\reports\\reports.html");;
	}
	@AfterSuite
	public void aftersuite()
	{
		extent.flush();
	}

}
