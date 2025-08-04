package testpkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.KPHomePage;

public class KPHomepageTest extends Baseclass {
	
	
	@Test
	public void test()
	{
		KPHomePage home=new KPHomePage(driver);
		home.addpropertyclick();
		String profilename=home.profname();
		System.out.println("profilename="+profilename);
		Assert.assertEquals(profilename, "Rugma");
	}
	

}
