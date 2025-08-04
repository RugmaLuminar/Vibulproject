package testng;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Windowhandler {
	WebDriver driver;

	@BeforeTest
	public void beforeTest() {
		
		driver = new ChromeDriver();
		driver.get("https://www.google.com");
	
	}
	
	@Test
	public void test()
	{
	
		System.out.println(driver.getTitle());
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.ebay.com");
		driver.switchTo().newWindow(WindowType.TAB); 
		driver.get("https://www.amazon.com");
		ArrayList<String> li=new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(li.get(1));
		System.out.println(driver.getTitle());
			 
	}

}
