package pkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkCount {
	ChromeDriver driver;
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.google.com");
	}

	@Test
	public void linkcount()
	{
		List<WebElement> list=driver.findElements(By.tagName("a"));
		System.out.println("total no of links="+list.size());
		 
		for(WebElement ele:list)
		{
			String link=ele.getDomAttribute("href");
			verify(link);	
		}		
	}

	private void verify(String link) {
		
		try
		{
			URI u=new URI(link);
			HttpURLConnection con=(HttpURLConnection) u.toURL().openConnection();
			if(con.getResponseCode()==200)
			{
				System.out.println("successfull:response code is 200----"+link);
			}
			else if (con.getResponseCode()==404)
			{
				System.out.println("broken link:response code is 404---"+link);
			}
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		
	}
}
