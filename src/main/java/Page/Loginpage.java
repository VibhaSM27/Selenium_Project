package Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
WebDriver driver;
public Loginpage(WebDriver driver) {
	PageFactory.initElements(driver,this);
	
}

//locate the element
@FindBy(id="user-name")
WebElement userName;

@FindBy(id="password")
WebElement passWord;

@FindBy(id="login-button")
WebElement loginbtn;

//actions
public void enterUserName(String un) {
	userName.sendKeys(un);
}

public void enterPwd(String pwd) {
	passWord.sendKeys(pwd);
}

public void clicklogin() {
	loginbtn.click();
}

}
