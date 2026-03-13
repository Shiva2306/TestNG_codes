package day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AnnotationsDemo {

	WebDriver driver;
 @BeforeSuite
 void launchapplication() throws InterruptedException
 {
	  driver = new ChromeDriver();
	 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	 driver.manage().window().maximize();
	 
	 Thread.sleep(5000);
	 
	//Nullpointer exception - we get driver reference variable is not initialized properly 
 }
 
 
 //priority - to control order of execution
 //negative numbers is also allowed
 @Test(priority=0)
 void username() throws InterruptedException
 {
	 driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
	 Thread.sleep(5000);

 }
 
 @Test(priority=1)
 void password() throws InterruptedException
 {
	 driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
	 Thread.sleep(5000);

 }
 
 @Test(priority=3)
 void login() throws InterruptedException
 {
	 driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
	 Thread.sleep(5000);

 }
 
 @AfterSuite
 void close()
 {
	 driver.close();
 }

 //Suite - Database connections
 //Test - Collection of classes(Test cases)
 //Class - It will run the given class
 //method - browser instance is created for every method
 
}
