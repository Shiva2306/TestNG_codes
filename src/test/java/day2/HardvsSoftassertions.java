package day2;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardvsSoftassertions {

	//Assertions - Validation point to check if expected and actual result match
	//Assertions types - Hard  & Soft assertion
	
//	@Test
//	void hardassertion()
//	{
//		System.out.println("This is test 1");
//		System.out.println("This is test 2");
//		Assert.assertEquals(1,  5);
//
//		System.out.println("This is test 3");
//		System.out.println("This is test 4");
//	}
	
	@Test
	void softassertion()
	{
		System.out.println("This is test 1");
		System.out.println("This is test 2");
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(1, 2);

		System.out.println("This is test 3");
		System.out.println("This is test 4");
		
		sa.assertAll();
	}

}
