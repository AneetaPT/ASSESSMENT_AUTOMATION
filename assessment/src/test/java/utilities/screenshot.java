package utilities;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenShot;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class screenshot {
	WebDriver driver;
	public screenshot(WebDriver driver)
	{
		this.driver=driver;
	}
	public void takeSs() throws IOException
	{
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src,new File("C:\\selenium\\selenium\\maven_testng_cucumber\\screenshots\\ss.png"));
//		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//        File dest = new File("C:\\selenium\\petstore_project\\screenshots\\"+filename+".png");
//        FileUtils.copyFile(src, dest);
	}
}
