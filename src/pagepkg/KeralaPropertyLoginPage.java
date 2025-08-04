package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class KeralaPropertyLoginPage {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"ulogin\"]")
	WebElement username;
	
	@FindBy(xpath="//*[@id=\"upass\"]")
	WebElement password;
	
	@FindBy(xpath="//*[@id=\"sub_logbtn\"]")
	WebElement loginbutton;
	
	
	public KeralaPropertyLoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	public void setValues(String username1,String password1)
	{
		username.sendKeys(username1);
		password.sendKeys(password1);
		
	}
	
	public void loginclick()
	{
		loginbutton.click();
	}
	
	
	
	
	
	
	
	
	

}
