package defaults;


import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class AlertsAndFramesPractice {

	public static void main(String[] args) {
		System.setProperty("WebDriver.chrome.driver", "D:\\\\chromedriver-win64\\\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/alertsWindows");
		
		driver.findElement(By.xpath("//span[text()='Alerts']")).click();
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,350)" );
		
		System.out.println("window is scrolled");
		
		driver.findElement(By.xpath("//button[@id='alertButton']")).click();
		
		Alert alert = driver.switchTo().alert();
		alert.accept();
		
		System.out.println("Alert is accepted");
		
		driver.findElement(By.xpath("//button[@id='timerAlertButton']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
		
		Alert alert1 = driver.switchTo().alert();
		String s = alert1.getText();
		System.out.println(s);
		
		
		

	}

}
