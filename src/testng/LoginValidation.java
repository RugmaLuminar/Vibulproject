package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginValidation {

	//https://keralaproperty.in/member/myhome/
	
	ChromeDriver driver;
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}
	
	@Test
	public void test() throws Exception 
	{
	 driver.findElement(By.xpath("//*[@id=\"ulogin\"]")).sendKeys("rugma@gmail.com");
	 driver.findElement(By.xpath("//*[@id=\"upass\"]")).sendKeys("123456");
	 driver.findElement(By.xpath("//*[@id=\"sub_logbtn\"]")).click();
	 Thread.sleep(1000);
	 String actualurl=driver.getCurrentUrl();
	 if(actualurl.equals("https://keralaproperty.in/member/myhome/"))
	 {
		 System.out.println("login successfull");
	 }
	 else
	 {
		 System.out.println("login failed");
	 }
	}
	
	//Navigation commands
	//driver.navigate().back();
	//driver.navigate().forward();
	//driver.navigate().refresh();
	//driver.navigate().to("");
	
	
	
	
	
	
	
	
}
