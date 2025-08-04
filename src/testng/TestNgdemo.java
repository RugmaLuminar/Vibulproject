package testng;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNgdemo {
	@BeforeTest
	public void setup()
	{
		System.out.println("browser open code");
	}
	
	@BeforeMethod
	public void urlloading()
	{
		System.out.println("url loading");
	}
	@Test(priority = 2,groups= {"smoke"})
	public void test1()
	{
		System.out.println("test1");
	}

	@Test(priority = 1,groups = {"sanity"})
	public void test2()
	{
		System.out.println("test2");
	}

	@Test(priority = 3,groups = {"smoke"})
	public void test3()
	{
		System.out.println("test3");
	}
	
	@Test(groups = {"sanity","regression"})
	public void test4()
	{
		System.out.println("test4");
	}
	
	@Test(groups = {"regression"})
	public void test5()
	{
		System.out.println("test5");
	}
	@AfterMethod
	public void aftmthd()
	{
		System.out.println("aftermethod");
	}
	@AfterTest
	public void tearDown()
	{
		System.out.println("after test");
	}

}
