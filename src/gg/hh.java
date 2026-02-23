package gg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class hh {
	static WebDriver driver;

	public static void openbrowser(String url) {
		driver = new ChromeDriver();
		driver.manage().window();
		driver.get(url);

	}

	public static void closebrowser() {
		driver.close();
		
	}

}
