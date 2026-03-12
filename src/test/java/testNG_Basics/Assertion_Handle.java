package testNG_Basics;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assertion_Handle {

	/*@Test
	void testTitle() {
		String expTitle = "Opencart";
		String actTitle = "Openshop";
		//1. Assert.assertEquals(expTitle, actTitle,"Title is not matched");
		if(expTitle.equalsIgnoreCase(actTitle)) {
			System.out.println("Test Passed");
			Assert.assertTrue(true);
		}
		else {
			System.out.println("Test Failed");
			Assert.assertTrue(false,"Title is not match");
		}
	}*/
	@Test
	void Handle_HardAssert() {
		System.out.println("Testing");
		System.out.println("Testing");
		Assert.assertEquals(2,1);
		System.out.println("Testing");
		System.out.println("Testing");
	}
	@Test
	void Handle_SoftAssert() {
		System.out.println("Handle Hard Assert..........");
		System.out.println("Testing");
		System.out.println("Testing");
		SoftAssert as = new SoftAssert();
		as.assertEquals(2, 1);
		System.out.println("Testing");
		System.out.println("Testing");
		as.assertAll();
	}
	
}
