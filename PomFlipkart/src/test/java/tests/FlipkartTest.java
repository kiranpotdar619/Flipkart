package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.FlipkartLogin;

public class FlipkartTest extends Base{

	@Test
	public void homepage() throws InterruptedException {
		FlipkartLogin login = new FlipkartLogin(driver);
		login.Open();
		login.search();
		String text = login.getTitle();
		login.actions();
		
		Assert.assertEquals("Laptops- Buy Products Online at Best Price in India - All Categories | Flipkart.com", text);
	}
}
