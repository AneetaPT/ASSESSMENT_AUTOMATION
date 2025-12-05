package stepdefinition;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObjects.homepage;
import utilities.extentreports;
import utilities.screenshot;

public class register extends extentreports {
	WebDriver driver;
	homepage l;
	screenshot ss=new screenshot(hooks.driver);
	public register()
	{
		this.driver=hooks.driver;
	}
	@Given("user is in the registration page to check valid credentials")
	public void user_is_in_the_registration_page_to_check_valid_credentials() {
	    logger=extent.startTest("Registration with valid credentials");
	    l=new homepage(hooks.driver);
	    l.clickRegister();
	}
	@When("user enter valid {string} {string} {string} {string} {string}")
	public void user_enter_valid(String string, String string2, String string3, String string4, String string5) {
	    driver.findElement(By.id("FirstName")).sendKeys(string);
	    driver.findElement(By.id("LastName")).sendKeys(string2);
	    driver.findElement(By.id("Email")).sendKeys(string3);
	    driver.findElement(By.id("Password")).sendKeys(string4);
	    driver.findElement(By.id("ConfirmPassword")).sendKeys(string5);
	    driver.findElement(By.xpath("//*[@id=\"register-button\"]")).click();
	}
	@Then("user navigates to home page")
	public void user_navigates_to_home_page() throws IOException {
		try {
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement text=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]")));
			String msg=text.getText();
			assertEquals(msg,"Your registration completed");
			logger.log(LogStatus.PASS, "Registration completed successfully");
	    	//Allure.step("tc1 passed");
		}
		catch(AssertionError e)
		{
			logger.log(LogStatus.FAIL,"Registration Failed");
	    	ss.takeSs();
	    	//Allure.addAttachment("screenshot taken successfully", e.getMessage())
			throw e;
		}
	   
	}
	
	@Given("user is in the registration page to check invalid credentials")
	public void user_is_in_the_registration_page_to_check_invalid_credentials() {
	    logger=extent.startTest("Registration with invalid credentials");
	    l=new homepage(hooks.driver);
	    l.clickRegister();

	}
	@When("user enter invalid {string} {string} {string} {string} {string}")
	public void user_enter_invalid(String string, String string2, String string3, String string4, String string5) {
		 driver.findElement(By.id("FirstName")).sendKeys(string);
		    driver.findElement(By.id("LastName")).sendKeys(string2);
		    driver.findElement(By.id("Email")).sendKeys(string3);
		    driver.findElement(By.id("Password")).sendKeys(string4);
		    driver.findElement(By.id("ConfirmPassword")).sendKeys(string5);
		    
	}
	
	@Then("user stays in registration page")
	public void user_stays_in_registration_page() throws IOException {
		try {
			String msg=driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/form/div/div[2]/div[3]/div[2]/div[1]/span[2]/span")).getText();
			assertEquals(msg,"The password should have at least 6 characters.");
			logger.log(LogStatus.PASS, "Registration failed successfully due to inproper password");
	    	//Allure.step("tc1 passed");
		}
		catch(AssertionError e)
		{
			logger.log(LogStatus.FAIL,"Registration didn't Failed successfully");
	    	ss.takeSs();
	    	//Allure.addAttachment("screenshot taken successfully", e.getMessage())
			throw e;
		}
	}
}
