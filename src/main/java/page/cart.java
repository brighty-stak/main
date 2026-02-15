package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class cart {
public WebDriver driver;
@FindBy(xpath="//div[@class='cart dIb vM ']") WebElement cart;
@FindBy(xpath="//a[text()='BUY NOW']") WebElement item;
@FindBy(xpath="//input[@type='number']") WebElement number;
@FindBy(xpath="//input[@value='GET OTP']") WebElement otp;
@FindBy(xpath="//div[@class='lLogo dIb vM']") WebElement refresh;

public cart(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
public void clk() {
	cart.click();
}
public void clkk() {
	item.click();
}
public void cik(String name) {
	number.sendKeys(name);
}
public void cllk() {
	otp.click();
}
public void clyk() {
	refresh.click();
}
}
