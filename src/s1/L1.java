package s1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class L1 {
	WebDriver driver;

    public static void main(String[] args) throws InterruptedException {
        L1 mm = new L1();
        mm.m1();
        
        mm.m2();
        Thread.sleep(4000);
        mm.m4();
        mm.m5();

    }

    public void m1() {
        driver = new ChromeDriver();
        driver.get("https://www.amazon.in/");

    }

    public void m2() {
        try {
            WebElement submit = driver.findElement(By.className("a-button-text"));
            submit.click();
            m3();
        } catch (Exception e) {
            m3();
        }
    }

    public void m3() {
        WebElement icon = driver.findElement(By.className("hm-icon-label"));
        icon.click();
        /*WebElement icon1 = driver.findElement(By.className("hmenu-item"));
        icon1.click();*/
        

    }

    public void m4() {
        WebElement bestseller = driver.findElement(By.xpath("(//a[@class='hmenu-item'])[1]"));
        bestseller.click();


    }

    public void m5() {




    }

}


