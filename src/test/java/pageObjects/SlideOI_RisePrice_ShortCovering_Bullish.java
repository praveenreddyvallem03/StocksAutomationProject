package pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import pageLocators.SlideOI_RisePrice_PageLOcators;

public class SlideOI_RisePrice_ShortCovering_Bullish {
	public static WebDriver driver;

	public static void urlOfShortCoveringStocks() {
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--headless"); 
		driver = new FirefoxDriver(options);
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		driver.get(SlideOI_RisePrice_PageLOcators.SlideInOiRiseInPicePath);
	}

	public static void SlideOIRisePrice() throws InterruptedException {
//	WebDriver driver=new FirefoxDriver();
//	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));
//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//	driver.manage().window().maximize();
//	
//	driver.get(SlideOI_RisePrice_PageLOcators.SlideInOiRiseInPicePath);
		
		String red = "\u001B[31m";
        String reset = "\u001B[0m";
		try {
			WebDriverWait wait=new WebDriverWait (driver,Duration.ofSeconds(40));
			driver.findElement(SlideOI_RisePrice_PageLOcators.shortCoveringPath).click();
//			Thread.sleep(4000);
			System.out.println(
					red+"********************[  SLIDE In OI RISE In PRICE  (BULLISH) ]*****************"+reset);
//			List<WebElement> SlideOiRowData = driver.findElements(SlideOI_RisePrice_PageLOcators.riseInOIRowsDataPath);
			List<WebElement> SlideOiRowData = wait.until(
				    ExpectedConditions.visibilityOfAllElementsLocatedBy(SlideOI_RisePrice_PageLOcators.riseInOIRowsDataPath)
				);

			boolean SlideInOiStatus = false;
			for (int i = 0; i < SlideOiRowData.size(); i++) {
				if (SlideOiRowData.get(i).getText().contains("Stock Futures") || SlideOiRowData.get(i).getText().contains("Stock Options") ) {
					SlideInOiStatus = true;
					break;
				}
			}
			List<WebElement> StockOptionData = driver.findElements(
					By.xpath("//table[@id='oiSpurtsTable']//tbody/tr//following::td[text()='Stock Futures']//parent::tr| //table[@id='oiSpurtsTable']//tbody/tr//following::td[text()='Stock Options']//parent::tr"));
			for (WebElement sdata : StockOptionData) {
				System.out.println(sdata.getText());
			}

			System.out.println(
					red+"********************[  SLIDE In OI RISE In PRICE  (BULLISH) ]*****************"+reset);
			org.testng.Assert.assertTrue(SlideInOiStatus);
		} finally {
			driver.quit();

		}
	}
}
