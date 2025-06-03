package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class OfferDetailsPage {
    public Locator title;
    public Locator Review;
    public Locator address;

    public OfferDetailsPage(Page page) {
        this.title = page.locator("h2.ddb12f4f86.pp-header__title");
        this.Review = page.locator("div.f63b14ab7a.dff2e52086").nth(3);
        this.address = page.locator("div.b99b6ef58f.cb4b7a25d9");
    }
}
