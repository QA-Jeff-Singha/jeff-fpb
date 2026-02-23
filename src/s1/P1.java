package s1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class P1 {
	static WebDriver driver ;
public static void main(String[] args) throws Exception {
String browser = "chrome";
if(browser.equals("chrome")) {
	driver = new ChromeDriver();
}
if(browser.equals("edge")) {
	driver = new ChromeDriver();
}
driver.get("https://www.amazon.in/");
driver.manage().window().maximize();
Thread.sleep(5000);
System.out.println(driver.getCurrentUrl());
System.out.println(driver.getTitle());
//WebElement searchBar=driver.findElement(By.id("twotabsearchtextbox"));
//searchBar.sendKeys("shoes");
WebElement btn =
driver.findElement(By.cssSelector("button.a-button-text"));

btn.click();
WebElement cs = driver.findElement(By.cssSelector(".nav-input.nav-progressive-attribute"));
cs.sendKeys("tv");

WebElement searchIcon=driver.findElement(By.id("nav-search-submit-button"));
searchIcon.click();
Thread.sleep(4000);
WebElement linkText = driver.findElement(By.linkText("Sell on Amazon"));
linkText.click();
}
}
