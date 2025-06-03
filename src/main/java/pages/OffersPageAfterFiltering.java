package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class OffersPageAfterFiltering {
    public Locator offerCard;
    public Locator title;
    public Locator review;
    public Locator address;

    public OffersPageAfterFiltering(Page page) {
        this.offerCard = page.locator("[role='listitem']").first();
        this.title = page.locator("[data-testid='title']").first();
        this.review = page.locator(".f63b14ab7a.dff2e52086").first();
        this.address = page.locator("[data-testid='address']").first();
    }
}

