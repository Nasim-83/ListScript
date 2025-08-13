package com.list;

import java.util.Iterator;
import java.util.List;

import org.codehaus.plexus.languages.java.jpms.MainClassModuleNameExtractor;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class WebElementHandling {
	
public static void main(String[] args) {
	ChromeOptions chromoption=new ChromeOptions();
	
	chromoption.addArguments("--start-maximized");
//	wd.manage().window().maximize();
	WebDriver wd=new ChromeDriver(chromoption);
wd.get("https://www.amazon.in/");

//  By continueButtonLocator=   By.xpath("//button[@type='submit']");
//  WebElement continueButton=   wd.findElement(continueButtonLocator);
//continueButton.click();

  WebElement clickAccountLinksLocator= wd.findElement(By.cssSelector("#nav-link-accountList-nav-line-1"));
  Actions action=new Actions(wd);
  action.moveToElement(clickAccountLinksLocator).perform();
  
  
   By accountListLocator=    By.xpath("//div[@id='nav-al-your-account']/ul/li/a");
   
  List<WebElement> accountList= wd.findElements(accountListLocator);
  

  
  for(WebElement links:accountList)
  {
	  System.out.println("avaible list are" + links.getText());
  }




}
}
