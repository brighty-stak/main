package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class search {
public WebDriver driver;
@ FindBy(xpath="//div[@id='deskSearch']") WebElement search;
@FindBy(xpath="//input[@type='search']") WebElement box;
@FindBy(xpath="//input[@value='GO']") WebElement go;
@FindBy(xpath="//img[@id='6985804a9591655aeed835cc']") WebElement dress;
@FindBy(xpath="//img[@id='21934137']") WebElement top;
@FindBy(xpath="//span[@id='size_40252054']") WebElement size;
@FindBy(xpath="//div[@style='background:unset;']") WebElement wish;
@FindBy(xpath="//div[@id='DeskLogo']") WebElement logo;

public  search(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
public void a() {
	search.click();
}
public void b(String name) {
	box.sendKeys(name);
}
public void c() {
	go.click();
	
}
public void d() {
	dress.click();
}
public void e() {
	top.click();
}
public void f() {
	size.click();
}
public void g() {
	wish.click();
}
public void h() {
	logo.click();
}
}
