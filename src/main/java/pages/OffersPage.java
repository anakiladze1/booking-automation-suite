package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class OffersPage {
    public Locator offerCards;
    public Locator Filters;
    public Locator ReservationPolicy;
    public Locator ReviewScore;
    public Locator SortBy;
    public Locator SortByPrice;
    public Locator Prices;

    public OffersPage(Page page) {
        this.offerCards = page.locator("[role='listitem']");
        this.Filters=page.locator("[data-testid='filters-group-label-container']");
        this.ReservationPolicy=page.locator(".f6e3a11b0d.a19a26a18c.d8df6227ee.e95943ce9b.f321d6ad98");
        this.ReviewScore=page.locator(".f63b14ab7a.dff2e52086");
        this.SortBy=page.locator("[data-testid=\"sorters-dropdown-trigger\"]");
        this.SortByPrice= page.locator("text=Price (lowest first)");
        this.Prices= page.locator("[data-testid=price-and-discounted-price]");
    }


}
