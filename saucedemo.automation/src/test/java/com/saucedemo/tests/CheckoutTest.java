
package com.saucedemo.tests;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.saucedemo.base.BaseClass;
import com.saucedemo.pom.Cart;
import com.saucedemo.pom.Checkouts;
import com.saucedemo.pom.LoginPage;
import com.saucedemo.pom.Products;
import com.saucedemo.utilities.ExcelFileUtility;
import com.saucedemo.utilities.PropertyFileUtility;
import com.saucedemo.utilities.WebDriverUtility;

public class CheckoutTest extends BaseClass{
	@Test(groups="regression")
	public void checkouts() throws EncryptedDocumentException, IOException {
		String FIRSTNAME = excel.toReadDataFromExcel("CheckoutData", 1, 0);
		String LASTNAME = excel.toReadDataFromExcel("CheckoutData", 1, 1);
		String POSTALCODE = excel.toReadDataFromExcel("CheckoutData", 1, 2);

        // Add product to cart
		Products products=new Products(driver);
		
        products.getAddToCart().click();

        // Open cart
        products.getCart().click();

        // Click Checkout
        Cart cart=new Cart(driver);
        cart.getCheckouts().click();;

        // Enter checkout information
        Checkouts check=new Checkouts(driver);
        check.getFirstname().sendKeys(FIRSTNAME);
        check.getLastname().sendKeys(LASTNAME);
        check.getPostalcode().sendKeys(POSTALCODE);
        // Click Continue
        check.getContinue().click();
        System.out.println("Checkout information submitted successfully");
	}
}
