package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class HomePage {
    public Locator SearchBar;
    public Locator Place;
    public Locator Date;
    public Locator GuestAmount;
    public Locator CheckInDate;
    public Locator CheckoutDate;

    public HomePage(Page page) {
        this.GuestAmount = page.locator("button[aria-label*='Number of travelers']");
        this.Date = page.locator("[data-testid='searchbox-dates-container']");
        this.Place = page.locator("input[placeholder='Where are you going?']");
        this.CheckInDate=page.locator("span[data-date='2025-06-10']");
        this.CheckoutDate=page.locator("span[data-date='2025-06-15']");

        this.SearchBar =page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search"));;
    }
}


