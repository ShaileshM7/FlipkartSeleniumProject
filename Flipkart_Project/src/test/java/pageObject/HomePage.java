package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class HomePage extends BasePage{
	
	public HomePage(WebDriver Driver)
	{
		super(Driver);
	}
	
@FindBy(xpath="//img[@title='Flipkart']") WebElement icon_flipkart;
@FindBy(xpath="//input[@placeholder='Search for Products, Brands and More']") WebElement txt_searchbox;
@FindBy(xpath="//button[@title='Search for Products, Brands and More']") WebElement icon_search;
@FindBy(xpath="//img[@alt='Cart']") WebElement icon_cart;
@FindBy(xpath="//a[@title='Become a Seller']//img[@alt='Become a Seller']") WebElement icon_seller;
@FindBy(xpath="//img[@alt='Dropdown with more help links']") WebElement icon_moreoptions;
@FindBy(xpath="//a[@aria-label='Mobiles']") WebElement icon_mobiles;
@FindBy(xpath="//a[@aria-label='Electronics']") WebElement icon_electronics;
@FindBy(xpath="//a[@aria-label='Home & Kitchen']") WebElement icon_homekitichen;
@FindBy(xpath="//span[normalize-space()='Login']") WebElement icon_login;

	public void verifyFlipkartIcon() {
		boolean visible = icon_flipkart.isDisplayed();
		Assert.assertEquals(visible, true);
	}
	
	public void verifySearchBox(String search) {
		txt_searchbox.sendKeys(search);
		icon_search.click();
		Assert.assertNotEquals(Driver.getTitle(), "Online Shopping India Mobile, Cameras, Lifestyle & more Online @ Flipkart.com");
	}
	
	public void clickCartIcon() {
		icon_cart.click();
	}
	
	public void clickLogin() {
		icon_login.click();
	}
	
}
