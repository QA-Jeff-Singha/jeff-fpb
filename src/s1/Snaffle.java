package s1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Snaffle {
	static WebDriver driver;

	public static void main(String[] args) throws Exception {
driver = new ChromeDriver();
driver.get("https://www.snaffle.com.au/");
	
	
	}
}