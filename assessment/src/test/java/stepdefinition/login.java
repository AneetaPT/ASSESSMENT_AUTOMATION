package stepdefinition;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import jdk.jfr.internal.Logger;
import pageObjects.homepage;
import utilities.extentreports;
import utilities.screenshot;

public class login extends extentreports{
	WebDriver driver;
	homepage l;
	screenshot ss=new screenshot(hooks.driver);
	public login()
	{
		this.driver=hooks.driver;
	}
	@Given("user is in the login page to check valid credentials")
	public void user_is_in_the_login_page_to_check_valid_credentials() {
		  l=new homepage(hooks.driver);
		    l.clickLogin();
		    logger=extent.startTest("login with valid credentials");
	}
	@When("user enter valid {string} {string}")
	public void user_enter_valid(String string, String string2) {
		
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement email=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Email")));
			email.sendKeys(string);
			driver.findElement(By.id("Password")).sendKeys(string2);
			driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]/div[2]/div[2]/form/div[5]/input")).click();
			
	}
	@Then("user navigates to demowebshop home page")
	public void user_navigates_to_demowebshop_home_page() throws IOException {
		String s=driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[3]/div/div/div[2]/div[1]/h2")).getText();
	    try {
	    	assertEquals(s,"Welcome to our store");
	    	logger.log(LogStatus.PASS,"Login successfull");
	    	//Allure.step("tc1 passed");
	    }
	    catch(AssertionError e)
	    {
	    	logger.log(LogStatus.FAIL,"Login Failed");
	    	ss.takeSs();
	    	//Allure.addAttachment("screenshot taken successfully", e.getMessage());
	    	throw e;
	    }

	}
	@Given("user is in the login page to check invalid credentials")
	public void user_is_in_the_login_page_to_check_invalid_credentials() {
		  l=new homepage(hooks.driver);
		    l.clickLogin();
		    logger=extent.startTest("login with invalid credentials");
	}
	@When("user enter invalid {string} {string}")
	public void user_enter_invalid(String string, String string2) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement email=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Email")));
		email.sendKeys(string);
		driver.findElement(By.id("Password")).sendKeys(string2);
		driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]/div[2]/div[2]/form/div[5]/input")).click();
		
	}

@Then("user stays in login page")
public void user_stays_in_login_page() throws IOException {
	String s=driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]/div[2]/div[2]/form/div[1]/div/span")).getText();
    try {
    	assertEquals(s,"Login was unsuccessful. Please correct the errors and try again.");
    	logger.log(LogStatus.PASS,"Login Failed successfull due to incorrect password");
    	//Allure.step("tc1 passed");
    }
    catch(AssertionError e)
    {
    	logger.log(LogStatus.FAIL,"Login didn't Failed successfully");
    	ss.takeSs();
    	//Allure.addAttachment("screenshot taken successfully", e.getMessage());
    	throw e;
    }
}
}
