package TestScripts;

import java.net.MalformedURLException;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import Base.base;



public class TC01_VerifyTitle extends base {
	//base b;
	
	@BeforeMethod
	@Parameters({"OS","browser"})
	public void setUps(String OS,String browser) throws MalformedURLException, InterruptedException {
		//b=new base();
		base.setUp(OS,browser);
		System.out.println("N4Method running");
		
	}
	
	@Test
	
	public void verifyTitle() throws InterruptedException {
	
		String title=driver.getTitle();
		Thread.sleep(8000);
		System.out.println(title);
		Assert.assertEquals(title, "Automation Testing Practice");
	}
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
