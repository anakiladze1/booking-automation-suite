package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class TabletPage {
    public Locator SearchBar;
    public  TabletPage(Page page){
        this.SearchBar = page.getByText("Search").first();

    }
}
