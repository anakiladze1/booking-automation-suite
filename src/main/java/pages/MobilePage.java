package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class MobilePage {
    public Locator HamburgerManu;
    public Locator footers;
    public MobilePage (Page page){
        this.HamburgerManu=page.locator("[data-testid='header-mobile-menu-button']");
        this.footers=page.locator(".cec0620c60");

    }
}
