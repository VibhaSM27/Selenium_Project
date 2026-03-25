package ParabankAssignment;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

WebDriver driver;

public LoginPage(WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver, this);
}

@FindBy(name="username")
WebElement username;

@FindBy(name="password")
WebElement password;

@FindBy(xpath="//input[@value='Log In']")
WebElement loginbtn;

@FindBy(linkText="Register")
WebElement registerlink;

public void enterUsername(String un) {
	username.clear();
	username.sendKeys(un);
}

public void enterPassword(String pwd) {
	password.clear();
	password.sendKeys(pwd);
}

public void clickLogin() {
	loginbtn.click();
}

public void clickRegister() {
	registerlink.click();
}

}