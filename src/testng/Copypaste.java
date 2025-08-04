package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Copypaste {
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	@Test
	public void test1()
	{
		WebElement fullname=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[2]/input"));
		WebElement reddiffid=driver.findElement(By.xpath("//input[contains(@id,'login')]"));
		Actions act=new Actions(driver);
		fullname.sendKeys("abc");
		act.keyDown(fullname,Keys.CONTROL).sendKeys("a").sendKeys("c").keyUp(Keys.CONTROL);
		act.keyDown(reddiffid,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
		act.perform();
		
	}
}
