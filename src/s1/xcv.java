package s1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class xcv {
	static ChromeDriver aa;

	public static void main(String[] args) throws Exception {
		WebDriver rc = new ChromeDriver();
		rc.manage().window().maximize();

		rc.get("https://www.airindia.com/");
		Thread.sleep(5000);

		// WebElement pp =rc.findElement(By.xpath("//a[text()='Air India
		// Experience']"));
		// WebElement pp =rc.findElement(By.xpath("//a[contains(text(),'Air India
		// Experience')]"));
		WebElement pp = rc.findElement(By.xpath("//a[text()='Air India Experience']"));

		// WebElement pp =rc.findElement(By.xpath("//a[@id='headernav4']"));

		pp.click();
		Thread.sleep(1000);
		// WebElement pp1 =rc.findElement(By.xpath("//a[text()='In the Air']"));
		WebElement pp1 = rc.findElement(By.xpath("//a[contains(text(),'In the Air')]"));

		pp1.click();

		Thread.sleep(1000);

		pp1.sendKeys(Keys.ARROW_DOWN);
		pp1.sendKeys(Keys.ARROW_DOWN);
		pp1.sendKeys(Keys.ARROW_DOWN);

		WebElement pp11 = rc.findElement(By.xpath("//a[contains(text()='Bangalore to Delhi Flight')]"));

		pp11.click();
	}
}
