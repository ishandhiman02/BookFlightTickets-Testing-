package com.BokkFlight.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class HomePage {

	WebDriver driver;
	
	public HomePage(WebDriver driver)
	{
		this.driver= driver;
	}
	
	By closePopUP = By.xpath("//span[@class='commonModal__close']");
	By roundTripButton = By.xpath("//li[@data-cy=\"roundTrip\"]");
	By sourceCity = By.id("fromCity");
	By sourceSearchBox = By.xpath("//input[@aria-controls='react-autowhatever-1']");
	By destinationCity = By.id("toCity");
	By destinationSourceBox = By.xpath("//input[@aria-controls='react-autowhatever-1']");
	By departureDate = By.xpath("//div[@aria-label='Fri Nov 28 2025']");
	By returnDate = By.xpath("//div[@aria-label='Wed Sep 04 2025']");
	By searchButton = By.xpath("//a[@class='primaryBtn font24 latoBold widgetSearchBtn ']");
	
	//Action Methods
	
	public void closePopUp() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.findElement(closePopUP).click();
		Thread.sleep(2000);
	}
	
	public void clickRoundTripButton() throws InterruptedException
	{
		driver.findElement(roundTripButton).click();
		Thread.sleep(2000);
	}
	
	public void enterSourceCity(String fromCity) throws InterruptedException{
		driver.findElement(sourceCity).click();
		Thread.sleep(2000);
		driver.findElement(sourceSearchBox).sendKeys(fromCity);
		Thread.sleep(2000);
	    driver.findElement(By.xpath("//p[text()='"+fromCity+"']")).click(); 	
	}
	
	public void destinationSourceCity(String toCity)throws InterruptedException{
		driver.findElement(destinationCity).click();
		Thread.sleep(2000);
		driver.findElement(destinationSourceBox).sendKeys(toCity);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='"+toCity+"']")).click();
	}
	
	public void selectDepartureDate()
	{
		JavascriptExecutor js =(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(450,510)", "");
		driver.findElement(By.xpath("//div[@aria-label='Fri Nov 28 2025']")).click();
		//drive.findELement(By.xpath(departureDate);
	}
	
	public void selectReturnDate()
	{
		driver.findElement(By.xpath("//div[@aria-label='Wed Sep 04 2025']")).click();
//		driver.findElement(returnDate).click();
	}
	
	public void clickSearchButton()
	{
		driver.findElement(searchButton).click();
	}
	
}