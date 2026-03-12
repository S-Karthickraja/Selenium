package testNG_Basics;

import org.testng.annotations.*;

public class TestNG_Annotations {
	
		/*TC1: 
		 * 1. Login ----> Before Method
		 * 2. Search ----> @Test
		 * 3. Logout ----> After Method
		 * 4. Login
		 * 5. Adv Search --->@Test
		 * 6. Logout
		
		@BeforeMethod
		void login() {
			System.out.println("Login to the app....");
		}
		@Test
		void search() {
			System.out.println("Search the element...");
	    }
		@Test(priority=1)
		void advSearch(){
			System.out.println("Adv Search to the elemet...");
		}
		@AfterMethod
		void logOut() {
			System.out.println("Logout from app");
		}
		*/
		
		/*
		 * 1. Login---->@BeforeClass
		 * 2. Search --->@Test
		 * 3. AdvSearch ---->@Test
		 * 4. Logout --->@AfterClass
		 * similary for @BeforeSuite and @AfterSuite
		
		@BeforeClass
		void login() {
			System.out.println("This is login...");
		}
		@Test
		void search() {
			System.out.println("This is search....");
		}
		@Test(priority=22)
		void advSearch() {
			System.out.println("This is adv Search...");
		}
		@AfterClass
		void logout() {
			System.out.println("This is logout...");
		}
		*/
		
		/*
		@BeforeSuite
		void bs() {
			System.out.println("This is before Suite.....");
		}
		@AfterSuite
		void as() {
			System.out.println("This is After Suite.....");
		}
		@BeforeTest
		void bt() {
			System.out.println("This is Before Test....");
		}
		@AfterTest
		void at() {
			System.out.println("This is after Test....");
		}
		@BeforeClass
		void bc() {
			System.out.println("This is before Class...");
		}
		@AfterClass
		void ac() {
			System.out.println("This is after Class...");
		}
		@BeforeMethod
		void bm() {
			System.out.println("This is before Method....");
		}
		@AfterMethod
		void am() {
			System.out.println("This is After Method....");
		}
		@Test
		void search() {
			System.out.println("This is search...");
		}
		@Test(priority=1)
		void advSearch() {
			System.out.println("This is advSearch...");
		}
		Output:
		1.bs 2.bt 3.bc 4.bm 5.t1 6.am 7.bm 8.t2 9.am 10.ac 11.at 12.as
		
		*/
	@BeforeSuite
	void login() {
		System.out.println("This is login...");
	}
	@Test
	void search() {
		System.out.println("This is search....");
	}
	@Test(priority=22)
	void advSearch() {
		System.out.println("This is adv Search...");
	}
	@AfterSuite //AfterSuite is not need
	void logout() {
		System.out.println("This is logout...");
	}
		
		
}
