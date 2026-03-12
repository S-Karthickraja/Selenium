package testNG_Basics;

import org.testng.annotations.Test;

public class Priority_Cases {
	
	//Steps: 1. Open app 2. Login 3.Logout
	@Test(priority=1)
	void openApp(){
		System.out.println("opening application...");
	}
	@Test(priority=5)
	void login() {
		System.out.println("Login to application....");
	}
	@Test(priority=7)
	void logout() {
		System.out.println("Logout from application...");
	}
}
