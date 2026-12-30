package com.saucedemo.pom;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cart {
	public Cart(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	@FindBy(id="checkout")
	private WebElement Checkouts;
	@FindBy(xpath="//div[text()='Sauce Labs Backpack']")
	private WebElement SauceLabBag;
	@FindBy(id="remove-sauce-labs-backpack")
	private WebElement remove;
	@FindBy(xpath="//div[@class='cart_list']")
	private WebElement cartlist;
	
	public WebElement getCartlist() {
		return cartlist;
	}
	public WebElement getRemove() {
		return remove;
	}
	public WebElement getCheckouts() {
		return Checkouts;
	}
	public WebElement getSauceLabBag() {
		return SauceLabBag;
	}
	
	

}
