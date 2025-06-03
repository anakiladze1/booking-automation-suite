package steps;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import pages.DesktopPage;
import pages.HomePage;

import static data.Constants.PAGE;

public class DesktopPageStep {
    Page page;
   DesktopPage desktopPage;
    public DesktopPageStep(Page page) {
        this.page = page;
        this.desktopPage = new DesktopPage(page);

    }
    public DesktopPageStep setViewportAndNavigate() {
        page.setViewportSize(1920, 1080);
        page.navigate(PAGE);
        return this;
    }
    public DesktopPageStep NotVisibleHumurgerManu(){
        PlaywrightAssertions.assertThat(desktopPage.HamburgerManu).not().isVisible();
        return this;
    }
}
