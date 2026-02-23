package gg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

public class hh2 extends hh {
	public static void main(String[] args) {
		openbrowser("https://www.amazon.in/");

	}

	public static void click(int num) {
		WebElement dd = driver.findElement(By.xpath("//div{@data-value='search-alias=aps'}"));
		dd.click();
		for (int i = 0; i <= num; i++) {
			dd.sendKeys(Keys.ARROW_DOWN);
			if (i == 5) {
				dd.sendKeys(Keys.ENTER);
				break;
			}

		}
	}

}
