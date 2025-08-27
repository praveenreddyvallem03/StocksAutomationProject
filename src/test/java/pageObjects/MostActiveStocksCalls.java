package pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageLocators.MostActiveStocksCallsPageLocators;

public class MostActiveStocksCalls {
	public static WebDriver driver;

	public static void enterUrlForMostActive() {
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--headless"); 
	    driver = new FirefoxDriver(options);
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get(MostActiveStocksCallsPageLocators.MostActieStocksCalls);
	}
	public static void extarctStocksCallsData() throws InterruptedException {

//		WebDriver driver = new FirefoxDriver();
//		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		driver.manage().window().maximize();
//		driver.get(MostActiveStocksCallsPageLocators.MostActieStocksCalls);
		String red = "\u001B[31m";
        String reset = "\u001B[0m";
		try {
			WebDriverWait wait=new WebDriverWait (driver,Duration.ofSeconds(40));
		driver.findElement(MostActiveStocksCallsPageLocators.btnOfMostActiveStockCalls).click();
//		Thread.sleep(5000);
		System.out.println(red+"************************[  MOST ACTIVE STOCKS CALLS   ]*********************"+reset);
//		Thread.sleep(1000);
//		List<WebElement> rowsElement2 = driver.findElements(By.xpath("//table[@id='MACEquityTable']//tbody//tr//td[text()='Stock Options']//parent::tr | //table[@id='MACEquityTable']//tbody//tr//td[text()='Stock Futures']//parent::tr"));
	
		List<WebElement> rowsElement2 = wait.until(
			    ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//table[@id='MACEquityTable']//tbody//tr//td[text()='Stock Options']//parent::tr | //table[@id='MACEquityTable']//tbody//tr//td[text()='Stock Futures']//parent::tr")));
		for (int i = 0; i < rowsElement2.size(); i++) {		
			System.out.println(rowsElement2.get(i).getText());

		}
		boolean verifyStocksCameorNot= rowsElement2.get(1).getText().contains("Stock Options");
		System.out.println(red+"************************[  MOST ACTIVE STOCKS CALLS   ]*********************"+reset);
		Assert.assertEquals(verifyStocksCameorNot, true);
		}
		finally {
//		Thread.sleep(3000);
		driver.quit();
		}


	}

}
