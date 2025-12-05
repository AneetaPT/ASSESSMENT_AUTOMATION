package stepdefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class hooks {
	public static WebDriver driver;
	@Before
	public void before()
	{
		driver=new EdgeDriver();
		driver.get("http://demowebshop.tricentis.com");
	}
	@After
	public void after()
	{
		driver.quit();
	}
}
