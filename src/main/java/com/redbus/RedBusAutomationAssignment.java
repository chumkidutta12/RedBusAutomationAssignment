package com.redbus;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RedBusAutomationAssignment {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions chromeOptions= new ChromeOptions();
		chromeOptions.addArguments("--start---maximised");
		
		//I want to launch the browser!!!
		WebDriver wd= new ChromeDriver(chromeOptions);	// Runtime polymorphism //Interface: Multiple interface(multiple parenet) 
		WebDriverWait wait= new WebDriverWait(wd, Duration.ofSeconds(30));	//Synchronization
				
		//Object is a real world entity.
		//Visit redbus.in
		wd.get("https://www.redbus.in");
		wd.manage().window().maximize();
		
		By sourceButtonLocator= By.xpath("//div[contains(@class,\"srcDestWrapper\")][1]");
		//WebElement sourceButton=wd.findElement(sourceButtonLocator);
		WebElement sourceButton= wait.until(ExpectedConditions.visibilityOfElementLocated(sourceButtonLocator));
		sourceButton.click();
		
		By searchSuggesionSelectionLocator= By.xpath("//div[contains(@class,\"searchSuggestionWrapper\")]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(searchSuggesionSelectionLocator));		
		//Thread.sleep(4000);		
		WebElement searchTextBoxElement= wd.switchTo().activeElement(); //give me that textbox
		searchTextBoxElement.sendKeys("Mumbai");
		
		By searchCategoryLocator= By.xpath("//div[contains(@class,\"searchCategory\")]");
		//List<WebElement> searchList= wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(searchCategoryLocator));
		List<WebElement> searchList= wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(searchCategoryLocator,2));

		System.out.println(searchList.size());
		
		
		WebElement locationSearchResult =searchList.get(0);
		//Chainning of WebElements
		By locationNameLocator= By.xpath("//div[contains(@class,\"listHeader\")]");
		List<WebElement> locationList= locationSearchResult.findElements(locationNameLocator);
		System.out.println(locationList.size());
		
		
		for(WebElement location: locationList)
		{
			String lName= location.getText();
			
			if(lName.equalsIgnoreCase("Mumbai"))
			{
				location.click();
				break;
			}
		}
		
		// Focus on the To Selection !!!
		WebElement toTextBox= wd.switchTo().activeElement();
		toTextBox.sendKeys("Pune");
		
		By toSearchCategoryLocator= By.xpath("//div[contains(@class,\"searchCategory\")]");
		//List<WebElement> searchList= wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(searchCategoryLocator));
		List<WebElement> toSearchList= wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(toSearchCategoryLocator,2));
				WebElement toLocationCatagory=toSearchList.get(0);
				//Chainning of WebElements
				By toLocationNameLocator= By.xpath("//div[contains(@class,\"listHeader\")]");		
		
			List<WebElement> toLocationlist=toLocationCatagory.findElements(toLocationNameLocator);
			
			for (WebElement toLocation : toLocationlist)
			{
				if(toLocation.getText().equalsIgnoreCase("Pune"))
				{
					toLocation.click();
					break;
				}
			}
		
	}

}
