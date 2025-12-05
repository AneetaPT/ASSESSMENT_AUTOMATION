package stepdefinition;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.homepage;
import pageObjects.loginUtility;
import utilities.extentreports;
import utilities.screenshot;

public class logout extends extentreports{
	WebDriver driver;
	loginUtility lg;
	screenshot ss=new screenshot(hooks.driver);
	public logout()
	{
		this.driver=hooks.driver;
	}
	@Given("user is in the homepage page to perform logout")
	public void user_is_in_the_homepage_page_to_perform_logout() {
		
		lg=new loginUtility(hooks.driver);
		lg.performLogin("aneetatomy@gmail.com", "pass@123");
	    logger=extent.startTest("logout");
	}
	@When("user click on logout")
	public void user_click_on_logout() {
	   driver.findElement(By.linkText("Log out")).click();
	}
	@Then("user logged out successfully")
	public void user_logged_out_successfully() throws IOException {
		String s=driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[1]/div[2]/div[1]/ul/li[2]/a")).getText();
	    try {
	    	assertEquals(s,"Log in");
	    	logger.log(LogStatus.PASS,"Logged out successfull");
	    	//Allure.step("tc1 passed");
	    }
	    catch(AssertionError e)
	    {
	    	logger.log(LogStatus.FAIL,"Logout Failed");
	    	ss.takeSs();
	    	//Allure.addAttachment("screenshot taken successfully", e.getMessage());
	    	throw e;
	    }
	}
}
