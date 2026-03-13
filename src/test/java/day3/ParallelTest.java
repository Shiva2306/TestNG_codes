package day3;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParallelTest {
	
	WebDriver driver;
	
	@BeforeClass
	@Parameters({"browsers"})
	void setup(String br)
	{
		switch(br.toLowerCase())
		{
		case "chrome" :  driver = new ChromeDriver(); break;
		case "firefox" :  driver = new FirefoxDriver(); break;
		case "edge" :  driver = new EdgeDriver(); break;


		}
		
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			driver.manage().window().maximize();
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@Test(priority=1)
	void test() throws InterruptedException
	{
		
		
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");

		
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		
		Thread.sleep(2000);
		
		Assert.assertEquals(driver.getTitle(), "OrangeHRM");

	}
	
	@AfterClass
	void teardown()
	{
		driver.close();
	}

}
