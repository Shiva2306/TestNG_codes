package day2;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Dependsonmethods {

@Test(priority=1)
void login()
{
	Assert.assertTrue(true);
}

@Test(priority=2, dependsOnMethods = "login")
void search()
{
	Assert.assertTrue(true);

}
@Test(priority=3, dependsOnMethods = "login")
void addtocart()
{
	Assert.assertTrue(false);

}

@Test(priority=4, dependsOnMethods = "login")
void payment()
{
	Assert.assertTrue(true);

	
}
}
