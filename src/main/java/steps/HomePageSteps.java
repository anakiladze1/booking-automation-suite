package steps;

import com.microsoft.playwright.Page;
import io.qameta.allure.Step;
import pages.HomePage;

public class HomePageSteps {
    Page page;
    HomePage homePage;

    public HomePageSteps(Page page) {
        this.page = page;
        this.homePage = new HomePage(page);

    }
    @Step("Input place:")
    public HomePageSteps inputPlace(){
        homePage.Place.fill("Tbilisi");
        return this;
    }
    @Step("Select dates: Check-in, Check-out")
    public HomePageSteps selectDates(){
        homePage.Date.click();
        homePage.CheckInDate.click();
        homePage.CheckoutDate.click();
        return this;
    }
    @Step("Select guests amount")
    public HomePageSteps selectGuestsAmount(){
        homePage.GuestAmount.click();

        return this;
    }
    @Step("Click search button")
    public HomePageSteps clickSearch(){
        homePage.SearchBar.click();
        return this;
    }
}
