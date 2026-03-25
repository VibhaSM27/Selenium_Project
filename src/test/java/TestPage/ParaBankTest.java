package TestPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import ParabankAssignment.AccountOverviewPage;
import ParabankAssignment.LoginPage;
import ParabankAssignment.RegisterPage;

public class ParaBankTest {

	WebDriver driver;

	LoginPage login;
	RegisterPage register;
	AccountOverviewPage account;

	@BeforeMethod
	void setup() {

		driver = new ChromeDriver();
		driver.get("https://parabank.parasoft.com/parabank/index.htm");
		driver.manage().window().maximize();

		login = new LoginPage(driver);
		register = new RegisterPage(driver);
		account = new AccountOverviewPage(driver);
	}

	void loginToApp() {

		login.enterUsername("john");
		login.enterPassword("demo");
		login.clickLogin();
	}

	@Test(priority = 1)
	void validLogin() {
		loginToApp();
	}

	@Test(priority = 2)
	void invalidLogin() {

		login.enterUsername("pass");
		login.enterPassword("wrong");
		login.clickLogin();
	}

	@Test(priority = 3)
	void emptyUsername() {

		login.enterPassword("demo");
		login.clickLogin();
	}

	@Test(priority = 4)
	void emptyPassword() {

		login.enterUsername("john");
		login.clickLogin();
	}

	@Test(priority = 5)
	void emptyLogin() {

		login.clickLogin();
	}

	@Test(priority = 6)
	void clickRegisterLink() {

		login.clickRegister();
	}

	@Test(priority = 7)
	void registerUser() {

		login.clickRegister();

		register.enterFirstName("Vibha");
		register.enterLastName("SM");
		register.enterAddress("Bangalore");
		register.enterCity("Bangalore");
		register.enterState("Karnataka");
		register.enterZip("560001");
		register.enterPhone("987665657577");
		register.enterSSN("123");
		register.enterUsername("vibha123");
		register.enterPassword("12345");
		register.confirmPassword("12345");

		register.clickRegister();
	}

	@Test(priority = 8)
	void accountsOverview() {

		loginToApp();
		account.clickAccountsOverview();
	}

	@Test(priority = 9)
	void transferFunds() {

		loginToApp();
		account.clickTransferFunds();
	}

	@Test(priority = 10)
	void billPay() {

		loginToApp();
		account.clickBillPay();
	}

	@Test(priority = 11)
	void findTransactions() {

		loginToApp();
		account.clickFindTransactions();
	}

	@Test(priority = 12)
	void logout() {

		loginToApp();
		account.clickLogout();
	}

	@Test(priority = 13)
	void multipleLoginAttempt() {

		loginToApp();
		account.clickLogout();
		loginToApp();
	}

	@Test(priority = 14)
	void loginWithSpaces() {

		login.enterUsername(" ");
		login.enterPassword(" ");
		login.clickLogin();
	}

	@Test(priority = 15)
	void specialCharacterLogin() {

		login.enterUsername("@@@");
		login.enterPassword("@@@");
		login.clickLogin();
	}

	@Test(priority = 16)
	void longUsername() {

		login.enterUsername("abcdefghijkl");
		login.enterPassword("demo");
		login.clickLogin();
	}

	@Test(priority = 17)
	void longPassword() {

		login.enterUsername("john");
		login.enterPassword("abcdefghijkl");
		login.clickLogin();
	}

	@Test(priority = 18)
	void loginThenLogout() {

		loginToApp();
		account.clickLogout();
	}

	@Test(priority = 19)
	void navigationTest() {

		loginToApp();

		account.clickAccountsOverview();
		account.clickTransferFunds();
		account.clickBillPay();
	}

	@Test(priority = 20)
	void fullFlowTest() {

		loginToApp();

		account.clickAccountsOverview();
		account.clickTransferFunds();
		account.clickFindTransactions();
		account.clickLogout();
	}

	@AfterMethod
	void teardown() {

		if (driver != null)
			driver.quit();
	}

}