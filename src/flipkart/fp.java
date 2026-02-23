package flipkart;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class fp {
	WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		kp xx = new kp();
		xx.m1();
	}
}

class kp extends fp {
	public void m1() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		WebElement search = driver
				.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']"));
		search.sendKeys("shoes");
		Thread.sleep(3000);
		for (int i = 1; i <= 3; i++) {
			search.sendKeys(Keys.ARROW_DOWN);

		}
		search.sendKeys(Keys.ENTER);
		WebElement bb = driver.findElement(By.xpath("//div[.='PUMA']"));
		bb.click();
		Actions js = new Actions(driver);
		js.scrollByAmount(0, 2500).perform();
		js.scrollByAmount(0, 2500).perform();
		List<WebElement> dd = driver.findElements(By.xpath("//a[@target='_blank']"));
		int count = 0;
		for (WebElement ff : dd) {
			Thread.sleep(4000);
			ff.click();
			count++;

			if (count == 4) {

				break;
			}

		}
		WebElement ee = driver.findElement(By.xpath("//svg[text()='Add to cart']"));
		ee.click();

	}
}