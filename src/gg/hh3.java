package gg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class hh3 extends xs{
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.google.in/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement search = driver.findElement(By.xpath("//textarea[@jsname='yZiJbe']"));
		search.sendKeys("shoes");
		for (int i = 0; i <= 3; i++) {
		//	Thread.sleep(2000);
			thread();
			search.sendKeys(Keys.ARROW_DOWN);
		}

		search.sendKeys(Keys.ENTER);
	}
}
