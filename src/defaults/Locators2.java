package defaults;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.*;


public class Locators2 {

	public static void main(String[] args) throws InterruptedException {
		String name = "rahul";
		System.setProperty("webdriver.chrome.driver", "D:\\\\chromedriver-win64\\\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		String password = getPassword(driver);
		
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@type='text'and @id ='inputUsername']")).sendKeys(name);
		driver.findElement(By.xpath("//input[@type='password' and @name='inputPassword']")).sendKeys(password);
		driver.findElement(By.className("signInBtn")).click();
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.tagName("p")).getText());
		Assert.assertEquals(driver.findElement(By.tagName("p")).getText(), "You are successfully logged in.");
		driver.findElement(By.xpath("//div[@class='login-container']/h2")).getText();
		Assert.assertEquals(driver.findElement(By.xpath("//div[@class='login-container']/h2")).getText(), "Hello "+ name+",");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Log Out']")).click();
		driver.close();
	}
	
	public static String getPassword(WebDriver driver) throws InterruptedException
	{
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class='reset-pwd-btn']")).click();
		String passwordText = driver.findElement(By.xpath("//p[@class='infoMsg']")).getText();
		System.out.println(passwordText);
		//Please use temporary password 'rahulshettyacademy' to Login.
		String[] passwordArray=passwordText.split("'");
		//0th index - Please use temporary password
		//1st index - rahulshettyacademy' to Login.
		System.out.println(passwordArray[1]);
		
		String password1=passwordArray[1].split("' ")[0];
		System.out.println(password1);
		
		//0th index - rahulshettyacademy
		//1st index - to Login.
		
	
		
		return password1;
		
	}
	
	

}
