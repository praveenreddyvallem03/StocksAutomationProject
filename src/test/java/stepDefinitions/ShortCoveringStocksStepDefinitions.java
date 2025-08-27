package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pageObjects.SlideOI_RisePrice_ShortCovering_Bullish;

public class ShortCoveringStocksStepDefinitions {

	@Given("Enter The Application Url for Short Covering Stocks")
	public void enter_the_application_url_for_short_covering_stocks() {
		SlideOI_RisePrice_ShortCovering_Bullish.urlOfShortCoveringStocks();
	}

	@When("Click On Slide In Oi Rise Price Stocks Calls Data")
	public void click_on_slide_in_oi_rise_price_stocks_calls_data() throws InterruptedException {
		SlideOI_RisePrice_ShortCovering_Bullish.SlideOIRisePrice();
	}

}
