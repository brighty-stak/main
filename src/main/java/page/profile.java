package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class profile {
public WebDriver driver;
@FindBy(xpath="//div[@id='desktop_profile']") WebElement profile;
@FindBy(xpath="//div[text()='return & refund']") WebElement fund;
@FindBy(xpath="//div[text()='Scrapbooks']") WebElement scrp;
@FindBy(xpath="//div[text()='Orders']") WebElement order;
@FindBy(xpath="LR Credits") WebElement credits;
@FindBy(xpath="//div[@id='DeskLogo']") WebElement logo;

public profile(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
public void u() {
	profile.click();
}
public void v() {
	fund.click();
}
public void w() {
	scrp.click();
}
public void x() {
	order.click();
}
public void y() {
	credits.click();
}
public void z() {
	logo.click();	
}
}
