package defaults;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestiveDropdowns {

	public static void main(String[] args) throws InterruptedException {
	/*	System.setProperty("webdriver.chrome.driver", "D:\\\\chromedriver-win64\\\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@id='autosuggest']")).sendKeys("IND");
		
	List<WebElement> options = driver.findElements(By.cssSelector("li[@class='ui-menu-item'] a"));
		Thread.sleep(3000);
		System.out.println(options.get(0));
		System.out.println(options.get(1));
		for(WebElement option : options)
		{
			if(option.getText().equalsIgnoreCase("India"))
			{
				System.out.println(option.getText());
				option.click();
				break;
			}
		}*/
		
		System.setProperty("webdriver.chrome.driver", "D:\\\\\\\\chromedriver-win64\\\\\\\\chromedriver.exe");

		WebDriver driver =new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

		driver.findElement(By.id("autosuggest")).sendKeys("ind");

		Thread.sleep(3000);

		List<WebElement> options =driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));


		for(WebElement option :options)

		{

		if(option.getText().equalsIgnoreCase("India"))

		{

		option.click();

		break;


		}
		}

	}

}
