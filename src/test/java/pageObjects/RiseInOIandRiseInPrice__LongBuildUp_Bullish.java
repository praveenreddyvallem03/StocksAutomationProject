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
import pageLocators.RiseInOiandRiseInPricePageLocators;

public class RiseInOIandRiseInPrice__LongBuildUp_Bullish {

	public static WebDriver driver;

	public static void urlOfRiseInOIRiseInPrice() {
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--headless"); 
		driver = new FirefoxDriver(options);
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		driver.get(RiseInOiandRiseInPricePageLocators.riseInOiAndRiseInPricePath);
	}

	public static void riseInOiandRiseInPrice() throws InterruptedException {
//		WebDriver driver=new FirefoxDriver();
//		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		driver.manage().window().maximize();
//		
//		driver.get(RiseInOiandRiseInPricePageLocators.riseInOiAndRiseInPricePath);
		WebDriverWait wait=new WebDriverWait (driver,Duration.ofSeconds(40));
        String red = "\u001B[31m";
        String reset = "\u001B[0m";
		try {
			driver.findElement(RiseInOiandRiseInPricePageLocators.clickRiseInOiRisePriceBtn).click();
//			Thread.sleep(5000);
			System.out.println(
					red+"********************[  RISE In OI ad RISE In PRICE (BULLISH) ]*****************"+reset);
//			List<WebElement> riseInOiRowData = driver.findElements(RiseInOiandRiseInPricePageLocators.getRowsData);
			List<WebElement> riseInOiRowData = wait.until(
				    ExpectedConditions.visibilityOfAllElementsLocatedBy(RiseInOiandRiseInPricePageLocators.getRowsData));

			for (int i = 0; i < riseInOiRowData.size(); i++) {
				System.out.println(riseInOiRowData.get(i).getText());
			}
			boolean riseInOiStatus = false;
			for (int i = 0; i < riseInOiRowData.size(); i++) {
				if (riseInOiRowData.get(i).getText().contains("Stock Futures")) {
					riseInOiStatus = true;
					break;
				}
			}

			List<WebElement> StockOptionData = driver.findElements(By
					.xpath("//table[@id='oiSpurtsTable']//tbody/tr//following::td[text()='Stock Futures']//parent::tr | //table[@id='oiSpurtsTable']//tbody/tr//following::td[text()='Stock Options']//parent::tr"));
			for (WebElement sdata : StockOptionData) {
				System.out.println(sdata.getText());
			}

			System.out.println(
					red+"********************[   RISE In OI ad RISE In PRICE (BULLISH) ]*****************"+reset);
			org.testng.Assert.assertTrue(riseInOiStatus);
		} finally {
			driver.quit();

		}
	}

}
