package Amazon;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Order {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		/*
		 * driver = new ChromeDriver(); driver.get("https://www.amazon.in/");
		 * driver.manage().window().maximize(); Thread.sleep(2000); WebElement Login =
		 * driver.findElement(By.id("nav-link-accountList-nav-line-1")); Login.click();
		 * Thread.sleep(2000); WebElement mail =
		 * driver.findElement(By.id("ap_email_login"));
		 * mail.sendKeys("jeffsingha692@gmail.com"); Thread.sleep(2000); WebElement
		 * continue1 =
		 * driver.findElement(By.xpath("//input[@aria-labelledby='continue-announce']"))
		 * ; continue1.click(); Thread.sleep(2000); WebElement pass =
		 * driver.findElement(By.id("ap_password")); pass.sendKeys("jeff1234");
		 * Thread.sleep(2000); WebElement signin =
		 * driver.findElement(By.id("signInSubmit")); signin.click();
		 * Thread.sleep(2000); // Login // Order WebElement search =
		 * driver.findElement(By.id("twotabsearchtextbox")); search.sendKeys("shampoo");
		 * search.sendKeys(Keys.ENTER); Thread.sleep(2000); List<WebElement> cart =
		 * driver.findElements(By.xpath("//button[.='Add to cart']")); int count = 0;
		 * for (WebElement cc : cart) { cc.click(); count++; if (count == 1) { break; }
		 * } Thread.sleep(2000); WebElement box =
		 * driver.findElement(By.id("nav-cart-text-container")); box.click();
		 * Thread.sleep(2000); WebElement check =
		 * driver.findElement(By.xpath("//input[@name='proceedToRetailCheckout']"));
		 * check.click(); Thread.sleep(2000); WebElement xy =
		 * driver.findElement(By.id("add-new-address-desktop-sasp-tango-link"));
		 * xy.click(); /* WebElement adres = driver .findElement(By.xpath(
		 * "//a[@data-csa-c-slot-id='add-new-address-non-mobile-tango-sasp-zero-address']"
		 * )); adres.click();
		 */
		/*
		 * Thread.sleep(2000); WebElement fill =
		 * driver.findElement(By.id("address-ui-widgets-DetectLocationButton-text"));
		 * fill.click(); Thread.sleep(2000); WebElement name =
		 * driver.findElement(By.id("address-ui-widgets-enterAddressFullName"));
		 * name.sendKeys("Jeff"); Thread.sleep(2000); WebElement no =
		 * driver.findElement(By.id("address-ui-widgets-enterAddressPhoneNumber"));
		 * no.sendKeys("7597080588"); Thread.sleep(2000);
		 * 
		 * WebElement adres2 =
		 * driver.findElement(By.id("address-ui-widgets-enterAddressLine1"));
		 * adres2.sendKeys("Virat-1 5/2 shiv nagar"); Thread.sleep(2000);
		 * 
		 * WebElement land = driver.findElement(By.id("address-ui-widgets-landmark"));
		 * land.sendKeys("Mahalaxmi departmental store"); Thread.sleep(2000);
		 * 
		 * WebElement use = driver .findElement(By.xpath(
		 * "//input[@data-csa-c-slot-id='address-ui-widgets-continue-address-btn-bottom']"
		 * )); use.click(); Thread.sleep(2000); List<WebElement> xx = driver
		 * .findElements(By.
		 * xpath("//span[contains(text(),'Please remove the item or select another address')]"
		 * ));
		 * 
		 * if (xx == driver.findElements( By.
		 * xpath("//span[contains(text(),'Please remove the item or select another address')]"
		 * ))) { { Thread.sleep(2000); for (WebElement xz : xx) { xz =
		 * driver.findElement(By.
		 * xpath("//button[@aria-label='Minimum quantity reached. Delete item']"));
		 * xz.click(); WebElement cb =
		 * driver.findElement(By.id("checkout-secondary-continue-button-id"));
		 * cb.click();
		 * 
		 * } } } Thread.sleep(2000); WebElement cod = driver.findElement(By.
		 * xpath("//span[text()='Cash on Delivery/Pay on Delivery']")); cod.click();
		 * WebElement us = driver .findElement(By.xpath(
		 * "//input[@aria-labelledby='checkout-primary-continue-button-id-announce']"));
		 * us.click(); if (xx == driver.findElements( By.
		 * xpath("//span[contains(text(),'Please remove the item or select another address')]"
		 * ))) { { Thread.sleep(2000); for (WebElement xz : xx) { xz =
		 * driver.findElement(By.
		 * xpath("//button[@aria-label='Minimum quantity reached. Delete item']"));
		 * xz.click(); WebElement cb =
		 * driver.findElement(By.id("checkout-secondary-continue-button-id"));
		 * cb.click();
		 * 
		 * } } }
		 */

		}
}