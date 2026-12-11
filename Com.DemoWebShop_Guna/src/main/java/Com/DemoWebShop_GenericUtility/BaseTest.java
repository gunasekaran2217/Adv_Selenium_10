package Com.DemoWebShop_GenericUtility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import Com.DemowebShop_POM.Home_Page;
import Com.DemowebShop_POM.Login_Page;
import Com.DemowebShop_POM.Welcome_Page;

public class BaseTest {
	public ExtentSparkReporter spark;
	public ExtentReports reports;
	public ExtentTest test;
	public FileUtility fileutil = new FileUtility();
	public WebDriver driver;
	public static WebDriver sDriver;
	public Welcome_Page welcomePage;
	public Login_Page loginPage;
	public Home_Page homePage;
	public WebDriverUtility webDriverUtil = new WebDriverUtility();

	@BeforeSuite
	public void beforeSuite() {
		System.out.println("Before Suite Database");
	}

	@BeforeTest
	public void beforeTest() {
		System.out.println("Before Test");
		spark = new ExtentSparkReporter(FrameWorkConstants.reportsPath);
		reports = new ExtentReports();
		reports.attachReporter(spark);
		test = reports.createTest("DemoWebShop");
	}

	@BeforeClass
	public void beforeClass() throws IOException {
		System.out.println("Before Class");
		String browser = fileutil.readDataFromPropertyFile("browserName");
		String url = fileutil.readDataFromPropertyFile("url");
		
		//String browser=System.getProperty("browserName");
		//String url=System.getProperty("baseUrl");
		
		if (browser.equalsIgnoreCase("chrome")) {
			System.out.println("Chrome Browser");
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			System.out.println("edge browser");
			driver = new EdgeDriver();
		} else if (browser.equalsIgnoreCase("firefox")) {
			System.out.println("firefox browser");
			driver = new FirefoxDriver();
		}
		sDriver = driver;
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
	}

	@BeforeMethod
	public void beforeMethod() throws IOException {
		System.out.println("Before Method");
		welcomePage = new Welcome_Page(driver);
		welcomePage.getLoginBtn().click();

		loginPage = new Login_Page(driver);
		loginPage.getEmailTextField().sendKeys(fileutil.readDataFromPropertyFile("username"));
		loginPage.getPasswordTextField().sendKeys(fileutil.readDataFromPropertyFile("password"));
		loginPage.getLoginBtn().click();

		homePage = new Home_Page(driver);
	}

	@AfterMethod
	public void afterMethod() {
		System.out.println("After Method");
		homePage.getLogoutBtn().click();
	}

	@AfterClass
	public void afterlass() throws InterruptedException {
		System.out.println("After Class");
		Thread.sleep(3000);
		driver.quit();
	}

	@AfterTest
	public void afterTest() {
		reports.flush();
	}

	@AfterSuite
	public void afterSuite() {
		System.out.println("");

	}

}
