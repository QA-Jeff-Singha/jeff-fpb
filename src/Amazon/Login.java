package Amazon;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");

		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement Login = driver.findElement(By.id("nav-link-accountList-nav-line-1"));
		Login.click();
		Thread.sleep(2000);
		WebElement mail = driver.findElement(By.id("ap_email_login"));
		mail.sendKeys("jeffsingha692@gmail.com");
		Thread.sleep(2000);
		WebElement continue1 = driver.findElement(By.xpath("//input[@aria-labelledby='continue-announce']"));
		continue1.click();
		Thread.sleep(2000);
		WebElement pass = driver.findElement(By.id("ap_password"));
		pass.sendKeys("jeff1234");
		Thread.sleep(2000);
		WebElement signin = driver.findElement(By.id("signInSubmit"));
		signin.click();
	}
}
