package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{
	
	public LoginPage(WebDriver Driver) {
		super(Driver);
	}

@FindBy(xpath="//input[@class='c3Bd2c yXUQVt']") WebElement txt_mobilenumber;
@FindBy(xpath="//button[normalize-space()='Request OTP']") WebElement btn_requestotp;
@FindBy(xpath="//a[normalize-space()='New to Flipkart? Create an account']") WebElement btn_createnewaccount;

	public void requestOTP(String number) {
		txt_mobilenumber.sendKeys(number);
		btn_requestotp.click();
	}
	
	public void clickNewUser() {
		btn_createnewaccount.click();
	}
	
}
