package ChatgptPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

 class BaseTest {
	
	WebDriver driver;
	
	@BeforeMethod
	public void setUp()
	{
		driver = new ChromeDriver();
	}
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}

}

public class LoginTest extends BaseTest{
	@Test
	public void testLogin()
	
	{
		driver.get("https://wwww.google.com");
	}
	
}


