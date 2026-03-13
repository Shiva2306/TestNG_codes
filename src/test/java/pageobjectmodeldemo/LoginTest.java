package pageobjectmodeldemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

//Actual test case class
public class LoginTest {
	
	WebDriver driver;
	
@BeforeClass
void setup()
{
	 driver = new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/login");
	
	driver.manage().window().maximize();
}

@Test
void test()
{
	//Here we will create an object of page object class - loginpage, so that we cam call its methods
	//Whenever we create an object, constructor will get invoked
//	Loginpage lp=new Loginpage(driver);
//	lp.setusername();
//	lp.setpassword();
//	lp.login1();
	
	Loginpage1 lp=new Loginpage1(driver);
	lp.setusername();
	lp.setpassword();
	lp.login1();

	Assert.assertEquals(driver.getTitle(), "The Internet");

}


@AfterClass
void teardown()
{
	driver.close();
}
	
	
}
