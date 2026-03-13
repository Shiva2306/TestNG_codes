package pageobjectmodeldemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

//Page object model using pagefactory
public class Loginpage1 {

	
		
		WebDriver driver;
		
		Loginpage1(WebDriver driver)
		{
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		
		
		@FindBy(id="username") WebElement user;
		@FindBy(id="password") WebElement pass;
		@FindBy(xpath="//i[@class='fa fa-2x fa-sign-in']") WebElement log;
		
		
		
		//Action method
		
		public void setusername()
		{
			user.sendKeys("tomsmith");

		}
		
		public void setpassword()
		{
			pass.sendKeys("SuperSecretPassword!");


		}
		
		public void login1()
		{
			log.click();


		}
		
		
}
