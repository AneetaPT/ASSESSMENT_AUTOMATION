package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import stepdefinition.hooks;
import utilities.screenshot;

public class loginUtility {
	WebDriver driver;
	homepage l;
	public loginUtility(WebDriver driver)
	{
		this.driver=hooks.driver;
	}
	public void performLogin(String uname,String password)
	{
		 l=new homepage(hooks.driver);
		l.clickLogin();
		driver.findElement(By.id("Email")).sendKeys(uname);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]/div[2]/div[2]/form/div[5]/input")).click();
		
	}
}
