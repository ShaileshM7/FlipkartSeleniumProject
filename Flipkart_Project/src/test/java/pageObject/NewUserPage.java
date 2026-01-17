package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class NewUserPage extends BasePage{
	
	public NewUserPage(WebDriver Driver)
	{
		super(Driver);
	}
	
@FindBy(xpath="//input[@class='c3Bd2c yXUQVt']") WebElement txt_mobilenumber; 
@FindBy(xpath="//button[@class='dSM5Ub Kv3ekh KcXDCU']") WebElement btn_continue;
@FindBy(xpath="//span[normalize-space()='Existing User? Log in']") WebElement link_existinguser;

	public void enterMobileNumber(String number) {
		txt_mobilenumber.sendKeys(number);
		btn_continue.click();
	}
	
	public void clickExistingUser() {
		link_existinguser.click();
	}


}
