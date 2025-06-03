package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class DataDrivenPage {
    public Locator SearchBar;
    public Locator Place;
    public Locator Date;
    public Locator Guest;
    public Locator GuestAmountIncrease;
    public Locator GuestAmountDecrease;
    public Locator GuestAmount;
    private final Page page;



    public DataDrivenPage(Page page) {
        this.page=page;
        this.Place = page.locator("input[placeholder='Where are you going?']");
        this.Guest = page.locator("button[aria-label*='Number of travelers']");
        this.GuestAmount = page.locator("span.e32aa465fd").first();
        this.GuestAmountIncrease=page.locator("button[aria-hidden='true'] svg").nth(1);
        this.GuestAmountDecrease=page.locator("button[aria-hidden='true'] svg").nth(0);



        this.Date = page.locator("[data-testid='searchbox-dates-container']");
        this.SearchBar = page.getByText("Search").first();
    }

    public Locator getCheckInDate(String checkIn) {
        return page.locator("span[data-date='" + checkIn + "']");
    }

    public Locator getCheckoutDate(String checkOut) {
        return page.locator("span[data-date='" + checkOut + "']");
    }

}
