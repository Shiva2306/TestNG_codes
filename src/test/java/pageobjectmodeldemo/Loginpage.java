package pageobjectmodeldemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

//PageObject model can be achieved in 2 ways
//1) Without pagefactory
//2) With Pagefactory


//Page Object Class - 80% of design
public class Loginpage {
	
	//Constructor is a special method which has same name as of class name
	//it does not have any return type, not even void
	//It is used to initialize instance/class variable
	
	WebDriver driver;
	
	Loginpage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	//Locators
	By user=By.id("username");
	By pass=By.id("password");
	By login=By.xpath("//i[@class='fa fa-2x fa-sign-in']");
	
	
	
	//Action method
	
	public void setusername()
	{
		driver.findElement(user).sendKeys("tomsmith");

	}
	
	public void setpassword()
	{
		driver.findElement(pass).sendKeys("SuperSecretPassword!");


	}
	
	public void login1()
	{
		driver.findElement(login).click();


	}
	
	

}
