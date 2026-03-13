package day3;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

//Parameterization - Dataprovider & parallel testing
//we are passing data as parameter

//Data provider is used to run same test method multiple times with different set of data


public class Dataprovider {
	
	WebDriver driver;
	
	@Test(dataProvider="getdata")
	void test(String username, String password)
	{
		 driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(username);
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);

		
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

	}
	
	@DataProvider
	Object[][] getdata()
	{
		 Object[][] data = new Object[3][2];
		 
		 data[0][0] = "Admin";
		 data[0][1] = "admin123";
		 
		data[1] [0]= "Kumar";
		data[1][1]= "2345678";
		
		data[2][0]= "raj";
		data[2][1]= "raj123";
		
		return data;
		
	}

}
