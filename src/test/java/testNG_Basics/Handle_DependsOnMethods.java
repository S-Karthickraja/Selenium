package testNG_Basics;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Handle_DependsOnMethods {
	
	//1. Openapp 2. Login 3. Search 4. AdvSearch 5. Logout
	
	@Test(priority=1)
	void openApp() {
		Assert.assertTrue(true);
	}
	@Test(priority=2,dependsOnMethods={"openApp"})
	void login() {
		Assert.assertTrue(false);
	}
	@Test(priority=3,dependsOnMethods= {"login"})
	void search() {
		Assert.assertTrue(true);
	}
	@Test(priority=4,dependsOnMethods= {"login","search"})
	void advSearch() {
		Assert.assertTrue(true);
	}
	@Test(priority=5,dependsOnMethods= {"login"})
	void logout() {
		Assert.assertTrue(true);
	}

}
