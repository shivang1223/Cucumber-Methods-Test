package Runner;

import org.testng.annotations.Test;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "C:\\Users\\shivang.tiwari\\eclipse-workspace\\BrowserTest01\\src\\test\\java\\Feature",
		glue = "StepDef",
//		tags = "@tag1",
		plugin = {
				"pretty",
				"html:target/cucumber-reports"
		}
)

public class RunCucumber extends AbstractTestNGCucumberTests{
	@Test
	  public void f() {
	  }
}
