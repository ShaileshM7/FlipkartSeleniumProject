package testBase;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import pageObject.HomePage;

public class TC001_SearchProduct {
	
	WebDriver driver;
	
	void setup() {
		driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	void verifySearchProduct() {
		HomePage hp = new HomePage(driver);
		hp.verifySearchBox("Macbook");
		Assert.assertNotEquals(driver.getTitle(), "Online Shopping India Mobile, Cameras, Lifestyle & more Online @ Flipkart.com");
	}

	void teardown() {
		driver.quit();
	}
}
