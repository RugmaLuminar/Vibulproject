 package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class KPHomePage {
	WebDriver driver;
	@FindBy(xpath="/html/body/div[3]/div/div/div[1]/div/ul/li[3]/a")
	WebElement addproperty;
	
	@FindBy(xpath="/html/body/div[3]/div/div/div[1]/div/div[1]/div[2]/h4")
	WebElement profilename ;
	
	
	
	public KPHomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void addpropertyclick()
	{
		addproperty.click();
	}
	
	public String profname()
	{
		return profilename.getText();
	}
	

}
