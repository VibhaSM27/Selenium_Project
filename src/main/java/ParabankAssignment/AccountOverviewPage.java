package ParabankAssignment;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountOverviewPage {

WebDriver driver;

public AccountOverviewPage(WebDriver driver){
	this.driver = driver;
	PageFactory.initElements(driver,this);
}

@FindBy(linkText="Accounts Overview")
WebElement accountoverview;

@FindBy(linkText="Transfer Funds")
WebElement transferfunds;

@FindBy(linkText="Bill Pay")
WebElement billpay;

@FindBy(linkText="Find Transactions")
WebElement findtransactions;

@FindBy(linkText="Log Out")
WebElement logout;

public void clickAccountsOverview(){
	accountoverview.click();
}

public void clickTransferFunds(){
	transferfunds.click();
}

public void clickBillPay(){
	billpay.click();
}

public void clickFindTransactions(){
	findtransactions.click();
}

public void clickLogout(){
	logout.click();
}

}