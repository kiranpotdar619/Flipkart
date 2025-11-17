package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class FlipkartLogin {

	WebDriver driver;
	public FlipkartLogin(WebDriver driver) {
		this.driver=driver;
	}

	public void Open() {
		driver.get("https://www.flipkart.com/");
	}
	
	public void search() throws InterruptedException {
		driver.findElement(By.name("q")).sendKeys("Laptops" + Keys.ENTER);
		Thread.sleep(2000);
	}
	
	public String getTitle() {
		return driver.getTitle();
		
	}
	
	 public void actions() throws InterruptedException {
		 
		 driver.navigate().back();
		 Thread.sleep(7000);
		
		 
		 Actions act = new Actions(driver);
		 WebElement e = driver.findElement(By.xpath("//span[contains(text(),'Home & Furniture')]"));
		 act.clickAndHold(e).build().perform();
	
		 Thread.sleep(4000);
		 
		 driver.findElement(By.xpath("//a[normalize-space()='Kitchen & Dining']")).click();
		 Thread.sleep(4000);
		 
	 }
}



