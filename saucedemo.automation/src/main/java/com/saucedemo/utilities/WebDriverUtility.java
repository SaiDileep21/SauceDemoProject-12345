package com.saucedemo.utilities;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	//maximize the window
	public void maximize(WebDriver driver) {
		driver.manage().window().maximize();
	}
	//implicitly wait
	public void implicitlyWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	//explicit wait
	public void explicitWait(WebDriver driver,WebElement element) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	//switch to the frame
	public void switchToFrameWithIndex(WebDriver driver,int index) {
		driver.switchTo().frame(index);
	}
	public void switchToFrameWithName(WebDriver driver,String name) {
		driver.switchTo().frame(name);
	}
	public void switchToFrameWithRef(WebDriver driver,WebElement frameElement) {
		driver.switchTo().frame(frameElement);
	}
	//handling dropdown methods
	public void select(int index,WebElement element) {
		Select s=new Select(element);
		s.selectByIndex(index);
	}
	public void select(WebElement element,String value) {
		Select s=new Select(element);
		s.selectByValue(value);
	}
	public void selectByVisibleText(WebElement element,String text) {
		Select s=new Select(element);
		s.selectByVisibleText(text);
	}
	//switching to the pop
	public void switchToAlertAndAccept(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	public void switchToAlertAndDismiss(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}
	public void SwitchToAlertAndSendData(WebDriver driver,String text) {
		driver.switchTo().alert().sendKeys(text);
	}
	public String switchToAlertAndGetText(WebDriver driver) {
		String text = driver.switchTo().alert().getText();
		return text;
	}
	//handling mouse actions
	public void mouseHoverOnWebElement(WebDriver driver,WebElement element) {
		Actions act=new Actions(driver);
		act.moveToElement(element).perform();
	}
	public void clickOnWebElement(WebDriver driver,WebElement element) {
		Actions act=new Actions(driver);
		act.moveToElement(element).click().perform();
	}
	public void doubleClickOnWebElement(WebDriver driver,WebElement element) {
		Actions act=new Actions(driver);
		act.moveToElement(element).doubleClick().perform();
	}
	public void rightClickOnWebElement(WebDriver driver,WebElement element) {
		Actions act=new Actions(driver);
		act.moveToElement(element).contextClick().perform();
	}
	//switching the driver control btw window
	public void switchToWindow(WebDriver driver) {
		String parent=driver.getWindowHandle();
		Set<String> allWindowID = driver.getWindowHandles();
		for(String window:allWindowID) {
			if(!window.equals(parent)) {
				driver.switchTo().window(window);
				break;
			}
		}
	}
	//quit the browser
	public void quitTheBrowser(WebDriver driver) {
		driver.quit();
	}

}
