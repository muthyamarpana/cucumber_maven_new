package stepsPOM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class LoginPageSteps {
	
WebDriver driver = null;
LoginPage login;

@Given("user is on Home page")
public void user_is_on_home_page() {
   
	driver=new ChromeDriver();
	driver.get("https://www.rediff.com/");
}

@When("user clicks on signin link")
public void user_clicks_on_signin_link() throws InterruptedException {
	   driver.findElement(By.linkText("Sign in")).click();
	   Thread.sleep(5000);
}

@Then("verify title of next page")
public void verify_title_of_next_page() {
	   String title=driver.getTitle();
	   System.out.println(title);
	   Assert.assertEquals(title, "Rediffmail - Free Email for Login with Secure Access");
}

@When("user enters username and password")
public void user_enters_username_and_password() {
	login = new LoginPage(driver);
	login.enterUserName("jack");
	login.enterPassword("jack123");
}

@When("clicks on submit button")
public void clicks_on_submit_button() {
 login.clickSubmit();  
}

@Then("connect established and display message as Successful")
public void connect_established_and_display_message_as_successful() {
    
}

@Then("logout and close")
public void logout_and_close() {
    
}





}
