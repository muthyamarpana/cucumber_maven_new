//package stepDefinitions;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.Assert;
//
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//
//
//public class TC001_LoginStepDefinition {
//	WebDriver driver;
//	@Given("user is on Home page")
//	public void user_is_on_home_page() {
//	   System.out.println("Launch rediff");
//	   driver=new ChromeDriver();
//	   driver.get("https://www.rediff.com/");
//	   
//	}
//
//	@When("user clicks on signin link")
//	public void user_clicks_on_signin_link() throws InterruptedException {
//	   System.out.println("Click on Signin");
//	   driver.findElement(By.linkText("Sign in")).click();
//	   Thread.sleep(5000);
//	}
//
//	@Then("verify title of next page")
//	public void verify_title_of_next_page() {
//	   System.out.println("Verify title");
//	   String title=driver.getTitle();
//	   System.out.println(title);
//	   Assert.assertEquals(title, "Rediffmail - Free Email for Login with Secure Access");
//	   
//	}
//
////	@When("user enters username and password")
////	public void user_enters_username_and_password() {
////	   System.out.println("Enter username and password");
////	   driver.findElement(By.id("login1")).sendKeys("Jack");
////	   driver.findElement(By.id("password")).sendKeys("jack123");
////	}
//
//	@When("clicks on submit button")
//	public void clicks_on_submit_button() {
//	   System.out.println("Click on submit");
//	}
//
//	@Then("connect established and display message as Successful")
//	public void connect_established_and_display_message_as_successful() {
//	   System.out.println("Login is successful");
//	}
//
//	@Then("logout and close")
//	public void logout_and_close() {
//	    System.out.println("Logout and close");
//	    driver.quit();
//	}
//	@When("user enters valid username and invalid password")
//	public void user_enters_valid_username_and_invalid_password() {
//
//		System.out.println("enter valid username and invalid password");
//	}
//
//	@Then("error message is displayed")
//	public void error_message_is_displayed() {
//	  System.out.println("Invalid username or invalid Password entered...");
//	}
//
//	@When("user enters invalid username and valid password")
//	public void user_enters_invalid_username_and_valid_password() {
//		System.out.println("enter invalid username and valid password");
//
//	}
//	
//	@When("user enters valid username and no password")
//	public void user_enters_valid_username_and_no_password() {
//	    System.out.println("Enter username only");
//	}
//	@Then("error message")
//	public void error_message() {
//	    System.out.println("User Name or Password missing");
//	}
//	@When("user enters only password and no username")
//	public void user_enters_only_password_and_no_username() {
//	    System.out.println("Enter password only");
//	}
//	@When("user enters {string} and {string}")
//	public void user_enters_and(String un, String pwd) {
//		System.out.println("Enter username and password");
//		   driver.findElement(By.id("login1")).sendKeys(un);
//		   driver.findElement(By.id("password")).sendKeys(pwd);
//	}
//
//
//
//
//
//}
