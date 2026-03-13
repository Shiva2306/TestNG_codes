package day2;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Grouping {

	@Test(priority=1, groups="sanity")
	void register()
	{
		System.out.println("lets register");
	}
	
	@Test(priority=2, groups="regression")
	void login()
	{
		System.out.println("lets login");

	}
	
	@Test(priority=3, groups="sanity")
	void search()
	{
		System.out.println("lets search");

	}
	
	@Test(priority=4, groups={"sanity", "regression", "functional"})
	void addtocart()
	{
		System.out.println("lets addtocart");


	}

	@Test(priority=5, groups="regression" )
	void payment()
	{

		System.out.println("lets do payment");

	}
}
