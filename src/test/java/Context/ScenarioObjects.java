package Context;



import Utils.TestUtils;
import Utils.WebViewUtil;
import io.appium.java_client.AppiumDriver;
import pages.MobilePages.GeneralStorePage;
import pages.cartPage;
import pages.jdetailspage;

/**
 * World is scenario-scoped and will be injected into Steps & Hooks via PicoContainer.
 * Create Page objects here if you prefer DI to construct them once per scenario.
 * Important: Do NOT store driver here. Use DriverManager for driver operations.
 */
public class ScenarioObjects {

    private cartPage cartPage;
    private jdetailspage mobilePage;
    private GeneralStorePage generalStorePage;
    public final TestUtils utils;

    public ScenarioObjects() {

        this.utils = new TestUtils();// safe for all platforms
    }
    public cartPage getCartPage() {
        if (cartPage == null) {
            cartPage = new cartPage();
        }
        return cartPage;
    }

    public jdetailspage getMobilePage() {
        if (mobilePage == null) {
            mobilePage = new jdetailspage();
        }
        return mobilePage;
    }

    public GeneralStorePage getGeneralPage() {
        if (generalStorePage == null) {
            generalStorePage = new GeneralStorePage();
        }
        return generalStorePage;
    }


}



