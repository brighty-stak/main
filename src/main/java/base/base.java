package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

public class base {
	public WebDriver driver;
    public ExtentHtmlReporter htmlReporter;   
    public ExtentReports extent;              
    public ExtentTest test;                   

    String url = "https://www.limeroad.com/?src_id=navdeskoffers__4";

    @BeforeTest
    public void setup() {

        // Report setup
        htmlReporter = new ExtentHtmlReporter(".//extent//extent.html");
        extent = new ExtentReports();
        extent.attachReporter(htmlReporter);

        // Browser setup
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @BeforeMethod
    public void openUrl() {
        driver.get(url);
    }

}
