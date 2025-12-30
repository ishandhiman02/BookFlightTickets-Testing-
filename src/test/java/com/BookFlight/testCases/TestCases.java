package com.BookFlight.testCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.BokkFlight.pom.HomePage;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {
	
	WebDriver driver;
	
	@BeforeTest
	public void launchChromeBrowser()
	{
		WebDriverManager.chromedriver().setup(); 
		driver = new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void searchFlightTickets() throws InterruptedException {
		HomePage homePage = new HomePage(driver);
		homePage.closePopUp();
		homePage.clickRoundTripButton();
		homePage.enterSourceCity("Haryana");
		homePage.destinationSourceCity("Delhi");
		homePage.selectDepartureDate();
		homePage.selectReturnDate();
		homePage.clickSearchButton();
	}

	@AfterTest
	public void closeBrowser()
	{
		driver.close();
	}
}
