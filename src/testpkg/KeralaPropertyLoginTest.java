package testpkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.KeralaPropertyLoginPage;

public class KeralaPropertyLoginTest extends Baseclass {
	
	
	@Test
	public void logintest() throws Exception
	{
		KeralaPropertyLoginPage page=new KeralaPropertyLoginPage(driver);
		page.setValues("rugma@gmail.com", "123456");
		page.loginclick();
		Thread.sleep(2000);
		
	}
	
	
	

}
