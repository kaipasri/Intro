package defaults;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalendarAndRadioButtons {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\\\chromedriver-win64\\\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("(//input[@type='radio' and @value='RoundTrip'])[1]")).click();
		
		System.out.println(driver.findElement(By.xpath("(//input[@type='radio' and @value='RoundTrip'])[2]")).isSelected());
		
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("(//input[@type='radio' and @value='OneWay'])[1]")).click();
		
		System.out.println(driver.findElement(By.xpath("(//input[@type='radio' and @value='OneWay'])[1]")).isSelected());
		
		
		

	}

}
