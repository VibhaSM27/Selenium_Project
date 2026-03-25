package selenium.TestNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGAnnotations {

	@BeforeSuite
	void beforesuite() {
		System.out.println("before suite");
	}
	@BeforeTest
	void beforetest() {
		System.out.println("before test");
		
	}
	@BeforeClass
	void beforeclass() {
		System.out.println("before class");
	}
	
	@BeforeMethod
		void beforemethod() {
		System.out.println("before method");
	}
	
	@Test
	void test() {
		System.out.println("testing1");
	}
	@Test
//	void test1() {
//		System.out.println("testing2");
//	}
//	@Test
//	void test2() {
//		System.out.println("testing3");
//	}
	
	@AfterMethod
	void aftermethod() {
		System.out.println("after method");
	}
	
	@AfterClass
	void afterclass() {
		System.out.println("after class");
	}
	@AfterTest
	void aftertest() {
		System.out.println("after test");
	}
	@AfterSuite
	void aftersuite() {
		System.out.println("after suite");
	}
}
