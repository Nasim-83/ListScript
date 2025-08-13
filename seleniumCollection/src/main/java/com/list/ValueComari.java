package com.list;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ValueComari {

	public static void main(String[] args) {
		
		ChromeOptions chromeOptions=new ChromeOptions();
		chromeOptions.addArguments("--start-maximized");
		
		
		
		
		WebDriver driver =new ChromeDriver(chromeOptions);
		driver.get("https://www.amazon.in/");
//		driver.manage().window().maximize();
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		
		
		
		List<String> list=new ArrayList<>();
		
		list.add("Alexa Skills");
		list.add("Amazon Devices");
		list.add("Amazon Devices");
		
		List<WebElement>list1=	driver.findElements(By.xpath("//select[@id='searchDropdownBox']/option"));
		
		List<String> actual=new ArrayList<String>();
		
		for(WebElement li:list1)
		{
			actual.add(li.getText());
		}
		
		if(list.equals(actual))
		{
			System.out.println("matching");
		}
		else
		{
			
			System.out.println("not matching");
		}
			
	
		
		
		
		
	}

}
