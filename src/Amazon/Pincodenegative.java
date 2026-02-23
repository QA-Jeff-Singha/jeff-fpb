package Amazon;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pincodenegative {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");

		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement pc = driver.findElement(By.id("glow-ingress-line2"));
		pc.click();
		Thread.sleep(2000);
		WebElement pcd = driver.findElement(By.id("GLUXZipUpdateInput"));
		pcd.sendKeys("744302");
		WebElement apply = driver.findElement(By.xpath("//input[@aria-labelledby='GLUXZipUpdate-announce']"));
		apply.click();
		Thread.sleep(2000);
		WebElement search = driver.findElement(By.id("twotabsearchtextbox"));
		search.sendKeys("sofa");
		search.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		List<WebElement> cart = driver.findElements(By.xpath("//button[.='Add to cart']"));
		
		int count = 0;
		for (WebElement cc : cart) {
			Thread.sleep(2000);
			cc.click();
			count++;
			if (count == 4) {
				break;
			}
		}
		Thread.sleep(2000);
		List<WebElement> so = driver.findElements(By.xpath("//a[.='See options']"));
		
		
			for (WebElement ee : so) {
			Thread.sleep(2000);
			ee.click();
			count++;
			if (count == 4) {
				break;
			}
		}

	}
}