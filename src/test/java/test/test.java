package test;

import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import base.base;
import page.cart;
import page.page;
import page.profile;
import page.search;
import page.vmart;

public class test extends base {
@Test(priority =0 )
public void test1(){
WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
page p=new page(driver);
p.click1();
p.click2();
p.click3();
p.click4();
p.click5();
}
@Test(priority = 1)
public void test2() {
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	search s=new search(driver);
	s.a();
	s.b("top");
	s.c();
	s.d();
	s.e();
	s.f();
	s.g();
	s.h();
}
@Test(priority = 2)
public void test3() {
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	cart c=new cart(driver);
	c.clk();
	c.clkk();
	c.cik("8182879239");
	c.cllk();
	c.clyk();
								
}
@Test(priority = 3)
public void test4() {
WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
profile x=new profile(driver);
x.u();
x.v();
x.w();
x.x();
x.y();
x.z();
		
}
@Test(priority = 4)
public void test5() {
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	vmart v=new vmart(driver);
	v.vmart();
	v.image();
	v.New();
	v.type();
	v.dress();
	v.wish();
}

}