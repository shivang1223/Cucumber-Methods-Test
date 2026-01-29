package StepDef;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BrowserSteps {
	WebDriver driver;
	WebDriverWait wait;
	
	@Given("I invoke the browser")
	public void invoke_Browser()
	{
		driver = new ChromeDriver();
	}
	
	@Given("I maximize the browser window")
	public void maximize_Browser() {
		driver.manage().window().maximize();
	}
	
	@When("I scroll down the page")
	public void scroll_down () {
//		JavascriptExecuter js = (JavascriptExecuter) driver;
//		js.executeScript("window.scrollBy(0, 500);");
		((JavascriptExecutor)driver).executeScript("window.scrollBy(0,500);");
	}
	
	@When("I navigate back")
	public void navigate_back() {
		driver.navigate().back();
	}
	
	@When("I navigate forward")
	public void navigate_forward() {
		driver.navigate().forward();
	}
	
	@When("I refresh the application")
	public void app_refresh() {
		driver.navigate().refresh();
	}
	
	@When("I delete cookies")
	public void delete_cookies() {
		driver.manage().deleteAllCookies();
	}
	
	@Then("I validate the page title")
	public void Assertation() {
		String title = driver.getTitle();
		assert title != null && !title.isEmpty();
		
	}
	public void wait_static() throws InterruptedException  {
		Thread.sleep(3000);
	}
	public void wait_dynamic_implicit() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
	}
	public void wait_dynamic_explicit() {
		wait = new WebDriverWait(driver, Duration.ofSeconds(3000));
		wait.until(ExpectedConditions.titleContains("Google"));
	}
	public void close_browser() {
		driver.close();
	}
	public void quit_browser() {
		driver.quit();
	}
	
}
