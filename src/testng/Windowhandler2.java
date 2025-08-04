package testng;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Windowhandler2 {
	WebDriver driver;
	
	@BeforeTest
	public void beforeTest() {
		
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/popup.php");
	
	}
	
	@Test
	public void test()
	{
		
		driver.findElement(By.xpath("/html/body/p[1]/a")).click();
		
		ArrayList<String> li=new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(li.get(1));
		driver.findElement(By.xpath("/html/body/form/table/tbody/tr[5]/td[2]/input")).sendKeys("abc@gmail.com");
		
	}

}
