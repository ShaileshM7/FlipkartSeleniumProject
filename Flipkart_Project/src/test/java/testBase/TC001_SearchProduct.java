package testBase;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObject.HomePage;

public class TC001_SearchProduct {
	
	WebDriver driver;
	
	@BeforeClass
	void setup() {
		driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	@Test
	void verifySearchProduct() {
		HomePage hp = new HomePage(driver);
		hp.verifySearchBox("Macbook");
		Assert.assertNotEquals(driver.getTitle(), "Online Shopping India Mobile, Cameras, Lifestyle & more Online @ Flipkart.com");
	}
	
	@AfterClass
	void teardown() {
		driver.quit();
	}
}
