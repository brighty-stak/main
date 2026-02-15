package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class page {
public WebDriver driver;
@FindBy(xpath=" //div[@class='fs13 fwB taC ttU vM dIb ls1 cuP']	[1]") WebElement women;
@FindBy(xpath="//span[text()='Co Ord Set']") WebElement dress;
@FindBy(xpath="//img[@id='22295180']") WebElement set;
@FindBy(xpath="//div[@div='bg3 brp50 pR z1 h40']") WebElement next;
@FindBy(xpath="//div[@id='DeskLogo']") WebElement logo;

public page(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
public void click1() {
	 women.click();
}
public void click2() {
	dress.click();
}
public void click3() {
	set.click();
}
public void click4() {
	next.click();
}
public void click5() {
	logo.click();
}
}
