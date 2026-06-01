package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
@CucumberOptions(
		features="C:\\New folder (2)\\workspce\\cucumber_Maven_New\\src\\test\\java\\features\\TC001_LoginPOM.feature",
		glue = {"stepsPOM"},
		dryRun = false,
		plugin = {"pretty","html:target/cucumber-reports/cucumber-html-report.html","junit:target/cucumber-reports/cucumber-xml-report.xml"}

		)


public class TestRunner extends AbstractTestNGCucumberTests{

}
