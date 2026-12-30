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
public class RemoveFromCartTest extends BaseClass {
	@Test(groups="regression")
	public void removeFromCart() {
		//add to cart sauce lab bag pack
		Products products=new Products(driver);
		products.getAddToCart().click();
		
		// Click on cart icon
		products.getCart().click();
		
		//click on remove button
		Cart cart=new Cart(driver);
		cart.getRemove().click();
		
		//veriy the cart
		String cartItems = cart.getCartlist().getText();

		System.out.println("Cart details after removal: " + cartItems);
	}

}
