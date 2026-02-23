package gg;

import java.io.IOException;
import java.net.URL;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ques extends xs {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException, IOException {
		driver = new ChromeDriver();
		driver.get("https://flipkart.com");
		driver.manage().window().maximize();
		ques xx = new ques();
link();
		Thread.sleep(10000);
	}
	@SuppressWarnings("deprecation")
	public static void link() throws IOException {
		List<WebElement> link = driver.findElements(By.tagName("a"));
		System.out.println(link.size());
		int count = 0;
		 for(WebElement eachlink:link) {
			 String linkvalue = eachlink.getAttribute("href");
			 URL url = new URL(linkvalue);
			 HttpsURLConnection connection = (HttpsURLConnection) url.openConnection();
		 connection.connect();
		 int code = connection.getResponseCode();
		 if(code>=400) {
			 System.out.println(linkvalue);
		 count++;
		 }
		 }
		 System.out.println(count);
	}
	}
