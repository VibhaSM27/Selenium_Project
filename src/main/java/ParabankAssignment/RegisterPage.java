package ParabankAssignment;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {

WebDriver driver;

public RegisterPage(WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver, this);
}

@FindBy(id="customer.firstName")
WebElement firstname;

@FindBy(id="customer.lastName")
WebElement lastname;

@FindBy(id="customer.address.street")
WebElement address;

@FindBy(id="customer.address.city")
WebElement city;

@FindBy(id="customer.address.state")
WebElement state;

@FindBy(id="customer.address.zipCode")
WebElement zipcode;

@FindBy(id="customer.phoneNumber")
WebElement phone;

@FindBy(id="customer.ssn")
WebElement ssn;

@FindBy(id="customer.username")
WebElement username;

@FindBy(id="customer.password")
WebElement password;

@FindBy(id="repeatedPassword")
WebElement confirmpassword;

@FindBy(xpath="//input[@value='Register']")
WebElement registerbtn;

public void enterFirstName(String fn){ 
	firstname.sendKeys(fn);
	}

public void enterLastName(String ln){
	lastname.sendKeys(ln); 
	}

public void enterAddress(String ad){
	address.sendKeys(ad);
	}

public void enterCity(String c){ 
	city.sendKeys(c);
	}

public void enterState(String s){ 
	state.sendKeys(s); 
	}

public void enterZip(String z){ 
	zipcode.sendKeys(z);
	}

public void enterPhone(String p){ 
	phone.sendKeys(p);
	}

public void enterSSN(String s){ 
	ssn.sendKeys(s); 
	}

public void enterUsername(String u){
	username.sendKeys(u);
	}

public void enterPassword(String p){
	password.sendKeys(p);
	}

public void confirmPassword(String cp){ 
	confirmpassword.sendKeys(cp);
	}

public void clickRegister(){
	registerbtn.click();
}

}