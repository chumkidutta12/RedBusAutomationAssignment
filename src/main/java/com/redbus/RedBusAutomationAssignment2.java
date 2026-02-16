package com.redbus;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RedBusAutomationAssignment2 {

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
		selectLocation(wd, wait,"Mumbai");	// For Location
		selectLocation(wd, wait,"Pune");	// to Location
		
		
		By searchButtonLocator = By.xpath("//button[contains(@class,\"searchButtonWrapper\")]");
		WebElement searchButton=wait.until(ExpectedConditions.elementToBeClickable(searchButtonLocator));		
		searchButton.click();
		
		
		By primoButtonLocator = By.xpath("//div[contains(text(), \"Primo Bus\")]");
		WebElement primoButton=wait.until(ExpectedConditions.elementToBeClickable(primoButtonLocator));		
		primoButton.click();
		
		//Thread.sleep(5000);
		
		By tuppleWrapperLocator = By.xpath("//li[contains(@class, \"tupleWrapper\")]"); // found the row locator
		By busesNameLocator= By.xpath(".//div[contains(@class, \"travelsName\")]");		// bus name locator

		By eveningButtonLocator = By.xpath("//div[contains(text(), \"18:00-24:00\")]");
		WebElement eveningButton=wait.until(ExpectedConditions.elementToBeClickable(eveningButtonLocator));		
		eveningButton.click();
		
		By subTitleLocator = By.xpath("//span[contains(@class,\"subtitle\")]");
		WebElement subTitle=null;
		if(wait.until(ExpectedConditions.textToBePresentInElementLocated(subTitleLocator, "buses")))
		{
		 subTitle=wait.until(ExpectedConditions.visibilityOfElementLocated(subTitleLocator));	
		}
		System.out.println(subTitle.getText());
		
	
		
		//How to scroll in Selenium WebDriver!!
		//Next set of buses we need to scroll down to 3rd last element
		JavascriptExecutor js= (JavascriptExecutor)wd;
		
		
		while(true)	//Lazy Loading for us
		{
			//Get rows from pages!
			List<WebElement> rowList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tuppleWrapperLocator));
			List<WebElement> endOfList = wd.findElements(By.xpath("//span[contains(text(),\"End of list\")]"));
			if(!endOfList.isEmpty())
			{
				break;	//loops exit condition from the while loop
			}
			js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth'})", rowList.get(rowList.size()-3));

		}
		List<WebElement> rowList =wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tuppleWrapperLocator));
		for(WebElement row: rowList)
		{
			String busName= row.findElement(busesNameLocator).getText();
			System.out.println(busName);
		}
		System.out.println("Total no of Buses loaded with Primo and Evening Filter"+ rowList.size());

		
	}

	public static void selectLocation(WebDriver wd, WebDriverWait wait, String locationData) {
		WebElement searchTextBoxElement= wd.switchTo().activeElement(); //give me that textbox
		searchTextBoxElement.sendKeys(locationData);
		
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
			
			if(lName.equalsIgnoreCase(locationData))
			{
				location.click();
				break;
			}
		}
	}

}
