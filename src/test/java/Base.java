import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import steps.DataDrivenStep;
import steps.HomePageSteps;
import steps.filterStep;
import steps.PropertyDetailsStep;

import static data.Constants.PAGE;

public class Base {
    Playwright playwright;
    Browser browser;
    Page page;
    HomePageSteps steps;
    filterStep offersPageStep;
    PropertyDetailsStep propertyDetailsStep;
    DataDrivenStep dataDrivenStep;
    @BeforeClass
    public void setUp() {

        playwright = Playwright.create();
        BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions()
                .setHeadless(false)
                .setSlowMo(1500);


        browser = playwright.chromium().launch(launchOptions);
        page = browser.newPage();
        page.navigate(PAGE);
    }
    @BeforeMethod
    public void initSteps() {
        steps = new HomePageSteps(page);
        offersPageStep=new filterStep(page);
        propertyDetailsStep=new PropertyDetailsStep(page);
        dataDrivenStep=new DataDrivenStep(page);


    }

    @AfterClass
    public void closeBrowser() {
        browser.close();
        playwright.close();
    }
}
