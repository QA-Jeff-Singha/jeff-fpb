package s1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class CC1 {
	static WebDriver aa;
	int bb;

	public static void main(String[] args) throws Exception {
		CC1 xx = new CC1();
		xx.m1(0);

		/*
		 * String browser = "chrome"; if (browser.equals("chrome")) { aa = new
		 * ChromeDriver();
		 * 
		 * } if (browser.equals("edge")) { aa = new EdgeDriver();
		 * 
		 * }
		 * 
		 * aa.get("https://www.google.com");
		 * 
		 * aa.manage().window().maximize(); Thread.sleep(2000);
		 * aa.manage().window().minimize();
		 */
		/*
		 * WebDriver driver1 = new EdgeDriver(); driver1.get("https://www.edge.com");
		 * 
		 * driver1.manage().window().maximize(); driver1.manage().window().minimize();
		 * Thread.sleep(2000); driver.close(); driver.quit();
		 */
	}

	public void m1(int bb) {

		System.out.println(this.aa);
		aa = new ChromeDriver();
		aa.get("https://www.google.com");
	}
}
