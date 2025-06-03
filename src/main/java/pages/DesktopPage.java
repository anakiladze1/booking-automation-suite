package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class DesktopPage {
    public Locator HamburgerManu;
    public DesktopPage (Page page){
        this.HamburgerManu=page.locator("[data-testid='header-mobile-menu-button']");

    }
}
