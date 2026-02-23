package Amazon;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pincode {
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
		pcd.sendKeys("302012");
		WebElement apply = driver.findElement(By.xpath("//input[@aria-labelledby='GLUXZipUpdate-announce']"));
		apply.click();
		Thread.sleep(2000);
		WebElement search = driver.findElement(By.id("twotabsearchtextbox"));
		search.sendKeys("mobile");
		search.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		List<WebElement> cart = driver.findElements(By.xpath("//button[.='Add to cart']"));
		int count = 0;
		for (WebElement cc : cart) {
			Thread.sleep(2000);
			cc.click();
			count++;
			if (count == 15) {
				break;
			}
		}
		Thread.sleep(2000);
		WebElement gocart = driver.findElement(By.xpath(
				"//body[@class='a-aui_72554-c a-aui_killswitch_csa_logger_372963-t1 a-aui_template_weblab_cache_333406-c a-bw_aui_cxc_alert_measurement_1074111-c a-bw_aui_stepper_enable_strategies_1_1330429-c a-meter-animate']"));
		gocart.click();
		Thread.sleep(2000);
		List<WebElement> delete = driver.findElements(By.xpath("//span[@data-a-selector='decrement-icon']"));
		for (WebElement dd : delete) {
			dd.click();
			count++;
			if (count == 15) {
				break;
			}
		}

	}
}
