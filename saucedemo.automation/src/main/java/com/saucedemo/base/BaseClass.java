package com.saucedemo.base;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.saucedemo.pom.LoginPage;
import com.saucedemo.utilities.ExcelFileUtility;
import com.saucedemo.utilities.PropertyFileUtility;
import com.saucedemo.utilities.WebDriverUtility;

public class BaseClass {
	public WebDriver driver =null;
	public PropertyFileUtility property=new PropertyFileUtility();
	public WebDriverUtility webdriver=new WebDriverUtility();
	public ExcelFileUtility excel=new ExcelFileUtility();
	@BeforeSuite(groups="regression")
	public void configBS() {
		Reporter.log("DataBase connected",true);
	}
	
	@Parameters("BROWSER")
	@BeforeClass(groups="regression")
	public void configBC(@Optional("") String browser) throws IOException {
		String BROWSER = browser;
		if(BROWSER.equals("")) {
			BROWSER = property.getpropertyFile("browser");
		}
		if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
		}
		if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}
		if(BROWSER.equals("firefox")){
			driver=new FirefoxDriver();
		}
		//maximize the window
		webdriver.maximize(driver);
		//implicitly wait
		webdriver.implicitlyWait(driver);
	}
	@BeforeMethod(groups="regression")
	public void configBM() throws IOException {
		//navigate to the application
		String URL = property.getpropertyFile("url");
		String USERNAME = property.getpropertyFile("username");
		String PASSWORD = property.getpropertyFile("password");
		driver.get(URL);
		
		LoginPage login=new LoginPage(driver);
		//locate the username textfield and perform the action
		login.getUsername().sendKeys(USERNAME);
		//locate the password textfield and perform the action
		login.getPassword().sendKeys(PASSWORD);
		//locate the login button and perform action
		login.getLogin().click();
	}

	@AfterMethod(groups="regression")
	public void configAM() {
		Reporter.log("logout",true);
	}
	@AfterClass(groups="regression")
	public void configAC() {
		webdriver.quitTheBrowser(driver);
	}
	@AfterSuite(groups="regression")
	public void configAS() {
		Reporter.log("closed the database",true);
	}

}
