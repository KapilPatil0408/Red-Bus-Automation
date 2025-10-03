package com.redbus;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RedBusAutomationAssignment {

	public static void main(String[] args) {

		// WebDriver driver= new SafariDriver();

//		WebDriver driver = new ChromeDriver();
		
		WebDriver driver = new FirefoxDriver();
		driver.get("https://www.redbus.in/");
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

		By sourceButtonLocator = By.xpath(
				"//div[contains(@class,'inputAndSwapWrapper')]/div[contains(@class,'srcDestWrapper') and @role='button']");
		WebElement sourceButton = wait.until(ExpectedConditions.visibilityOfElementLocated(sourceButtonLocator));
		sourceButton.click();

		By searchSuggestionLocator = By.xpath("//div[contains(@class,'searchSuggestionWrapper')]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(searchSuggestionLocator));

		selectLocation(driver, wait, "Mumbai");
		selectLocation(driver, wait, "Pune");

		By searchButtonLocator = By.xpath("//button[contains(@class,'searchButtonWrapper')]");
		WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(searchButtonLocator));
		searchButton.click();

		By primoButtonLocator = By.xpath("//div[contains(@aria-label,'Primo')]");
		WebElement primoButton = wait.until(ExpectedConditions.elementToBeClickable(primoButtonLocator));
		primoButton.click();
		
		By tuppleWrapperLocator = By.xpath("//li[contains(@class,'tupleWrapper')]");
		By busNameLocator = By.xpath(".//div[contains(@class,'travelsName')]");
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tuppleWrapperLocator));

		By eveningButtonLocator = By.xpath("//div[contains(@aria-label,'18:00-24:00')]");
		WebElement eveningButton = wait.until(ExpectedConditions.elementToBeClickable(eveningButtonLocator));
		eveningButton.click();

		By subTitleLocator = By.xpath("//span[contains(@class,'subtitle')]");
		
		WebElement subTitle = null;
		if(wait.until(ExpectedConditions.textToBePresentInElementLocated(subTitleLocator, "buses"))) {
			subTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(subTitleLocator));
		}

		System.out.println(subTitle.getText());

		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		while(true) {
			
			List<WebElement> rowList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tuppleWrapperLocator));
			List<WebElement> endOfList= driver.findElements(By.xpath("//span[contains(text(),'End of list')]"));
			
			if(!endOfList.isEmpty()) {
				break;
			}
			js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth'})", rowList.get(rowList.size()-1));
		}
		
		List<WebElement> rowList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tuppleWrapperLocator));
		for(WebElement row: rowList) {
			System.out.println(row.findElement(busNameLocator).getText());
		}
		
		System.out.println("Total number of buses loaded with primo and evening filter: " + rowList.size());
	}

	public static void selectLocation(WebDriver driver, WebDriverWait wait, String locationData) {
		WebElement searchTextBoxElement = driver.switchTo().activeElement();
		searchTextBoxElement.sendKeys(locationData);

		By searchCategoryLocator = By.xpath("//div[contains(@class,'searchCategory')]");
		List<WebElement> searchCategory = wait
				.until(ExpectedConditions.numberOfElementsToBeMoreThan(searchCategoryLocator, 2));

		WebElement locationSearchResult = searchCategory.get(0);

		By locationNameLocator = By.xpath(".//div[contains(@class,'listItem')]");
		List<WebElement> locationList = locationSearchResult.findElements(locationNameLocator);

		for (WebElement location : locationList) {
			System.out.println(location.getText());
			if (location.getText().equalsIgnoreCase(locationData)) {
				location.click();
				break;
			}
		}

	}

}
