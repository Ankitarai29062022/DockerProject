package Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class LandingPage
{
	 protected WebDriver driver;
	
	public LandingPage(WebDriver driver) {
		System.out.println("This is page class constructor");
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	

}
