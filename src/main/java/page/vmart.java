package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class vmart {
public WebDriver driver;
@FindBy(xpath="//div[@id='newDeskVmart']	") WebElement vmart;
@FindBy(xpath="//img[@id='697a4ec60c6a2']") WebElement image;
@FindBy(xpath="//label[@for='srt2']	") WebElement New;
@FindBy(xpath="//div[@data-a='sleeve']	") WebElement type;
@FindBy(xpath="//img[@id='21599082']") WebElement dress;
@FindBy(xpath="//div[@class='dIb vM an-icon-love-rbrd ']") WebElement wish;

public vmart(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
public void vmart() {
	vmart.click();
}
public void image() {
	image.click();
}
public void New() {
	New.click();
}
public void type() {
	type.click();
}
public void dress() {
	dress.click();
}
public void wish() {
	wish.click();
}
}
