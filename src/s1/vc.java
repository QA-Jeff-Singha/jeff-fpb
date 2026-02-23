package s1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class vc {
	static WebDriver aa;

	public static void main(String[] args) throws Exception {
		aa = new ChromeDriver();
		aa.get("https://www.amazon.in/");
		aa.manage().window().maximize();
		WebElement search = aa.findElement(By.id("twotabsearchtextbox"));
		search.sendKeys("shampoo");
		search.sendKeys(Keys.ENTER);

		List<WebElement> bb = aa.findElements(By.xpath("//button[.='Add to cart']"));
		int cc = 0;
		for (WebElement dd : bb) {
			dd.click();
			cc++;
			Thread.sleep(3000);
			if (cc == 4) {
				break;
			}
		}
		WebElement ee = aa.findElement(By.xpath("//a[.='        Go to Cart    ']"));
	ee.click();
	WebElement ff = aa.findElement(By.xpath("//span[@data-a-selector='decrement-icon']"));
	ff.click();
	
	}
}
