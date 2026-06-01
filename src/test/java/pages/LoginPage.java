package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
WebDriver driver;
By txt_username=By.id("login1");
By txt_password = By.id("password");
By btn_submit = By.name("proceed");
public LoginPage(WebDriver driver) {
	// TODO Auto-generated constructor stub
	this.driver=driver;
}

//methods
public void enterUserName(String uname)
{
	driver.findElement(txt_username).sendKeys(uname);
}

public void enterPassword(String pwd)
{
	driver.findElement(txt_password).sendKeys(pwd);
}
public void clickSubmit()
{
	//driver.findElement(btn_submit).click();
	System.out.println("Submit button is clicked...");
}

}
