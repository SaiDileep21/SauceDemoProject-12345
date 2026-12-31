package com.saucedemo.tests;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.saucedemo.base.BaseClass;
import com.saucedemo.pom.Cart;
import com.saucedemo.pom.LoginPage;
import com.saucedemo.pom.Products;
import com.saucedemo.utilities.PropertyFileUtility;
import com.saucedemo.utilities.WebDriverUtility;

public class AddToCartTest extends BaseClass{
	@Test(groups="smoke")
	public void addToCart() {
		Products products=new Products(driver);
		//add to cart sauce lab bag pack
		products.getAddToCart().click();
		
		// Click on cart icon
		products.getCart().click();
		
        Cart cart=new Cart(driver);
		// Get product name from cart page
		String actualProduct = cart.getSauceLabBag().getText();

		// Print actual product name
		System.out.println("Actual product in cart: " + actualProduct);

		//the code is updated 
	}
	


}
