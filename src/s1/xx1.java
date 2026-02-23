package s1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class xx1 {
	static WebDriver xx1;

	public static void main(String[] args) throws Exception {
		xx1 = new ChromeDriver();
		xx1.get("https://www.airindia.com/");
		xx1.manage().window().maximize();
		Thread.sleep(10000);
		System.out.println(xx1.getTitle());
		System.out.println(xx1.getCurrentUrl());
		WebElement searchBar = xx1.findElement(By.id("search-button"));

		searchBar.click();

		WebElement searchButton = xx1.findElement(By.id("search"));
		searchButton.click();

		searchButton.sendKeys("jaipur");
		WebElement clickSearch = xx1.findElement(By.id("hiddensearch"));
		clickSearch.click();
	}
}
