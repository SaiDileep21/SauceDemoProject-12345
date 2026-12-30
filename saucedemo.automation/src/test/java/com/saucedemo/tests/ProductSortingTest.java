package com.saucedemo.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import com.saucedemo.base.BaseClass;
import com.saucedemo.pom.Cart;
import com.saucedemo.pom.LoginPage;
import com.saucedemo.pom.Products;
import com.saucedemo.utilities.PropertyFileUtility;
import com.saucedemo.utilities.WebDriverUtility;

public class ProductSortingTest extends BaseClass{
	@Test(groups="regression")
	public void products() {
		//locate the dropdown and select the sorting
		Products products=new Products(driver);
		WebElement sort = products.getDropdown();
		webdriver.select(0, sort);

		
		//verify 
		List<WebElement> allnames = products.getAllItems();
		System.out.println(allnames.size());
		for(WebElement ele:allnames) {
			System.out.println(ele.getText());
		}
	}


}
