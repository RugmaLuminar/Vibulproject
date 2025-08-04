package testng;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DatadrivenTest {
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
	}

	@Test
	public void test() throws Exception
	{
		FileInputStream f=new FileInputStream("C:\\Users\\Admin\\Desktop\\Book1vibul.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(f);//workbook
		XSSFSheet sh=wb.getSheet("Sheet1"); //return sheet details
		int r=sh.getLastRowNum(); //return entered rownumber
		for(int i=1;i<=r;i++)
		{
		String email=sh.getRow(i).getCell(0).getStringCellValue();
		String pswd=sh.getRow(i).getCell(1).getStringCellValue();
		System.out.println("email="+email +"pswd="+pswd);
		//driver.get("https://www.facebook.com");
		driver.findElement(By.id("email")).clear();
		driver.findElement(By.id("email")).sendKeys(email);
		driver.findElement(By.id("pass")).clear();
		driver.findElement(By.id("pass")).sendKeys(pswd);
		driver.findElement(By.name("login")).click();
		Thread.sleep(3000);
		driver.navigate().back();
		}
		
		
	}
}
