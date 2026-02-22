package scenarios.Stepdefinitions.MobilestepDef;

import Context.ScenarioObjects;
import Utils.TestUtils;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class GeneratlstorestepDef {

    TestUtils utils;
    private final ScenarioObjects sc;
    private int productCountBeforeBackground;
    private int cartCountBefore;
    private int cartCountAfter;

    public GeneratlstorestepDef(ScenarioObjects scenarioObjects) {
        this.utils = scenarioObjects.utils;
        this.sc = scenarioObjects;
    }

    @Given("General Store application is launched")
    public void generalStoreApplicationIsLaunched() {
        sc.getGeneralPage().Applaunch();
        utils.log().info("App is launched");
    }

    @When("user completes the initial form")
    public void userCompletesTheInitialForm() {
        sc.getGeneralPage().formSubmit();
    }

    @When("user adds multiple products to the cart")
    public void userAddsMultipleProductsToTheCart() {
        sc.getGeneralPage().scrollAndAddProductByName("Converse All Star",2);
        sc.getGeneralPage().scrollAndAddProductByName("Air Jordan 9 Retro",2);
    }

    @And("user opens the cart screen")
    public void userOpensTheCartScreen() {
        sc.getGeneralPage().clickCart();
    }

    @Then("cart total should match the calculated product total")
    public void cartTotalShouldMatchTheCalculatedProductTotal() {

        double expectedTotal =
                sc.getGeneralPage().getCalculatedCartTotal();

        double actualTotal =
                sc.getGeneralPage().getDisplayedCartTotal();

        Assert.assertEquals(actualTotal, expectedTotal,
                "Cart total mismatch");
    }


    /* ---------- SCENARIO 2 ---------- */

    @When("user adds a product to the cart")
    public void userAddsAProductToTheCart() {
        sc.getGeneralPage().scrollAndAddProductByName("Jordan Lift Off", 4);
        sc.getGeneralPage().scrollAndAddProductByName("PG 3", 4);
        sc.getGeneralPage().scrollAndAddProductByName("Nike SFB Jungle", 4);
        sc.getGeneralPage().clickCart();
        productCountBeforeBackground =
                sc.getGeneralPage().getCartItemCount();
    }

    @And("User sent app to background")
    public void userSentAppToBackground() {
        sc.getGeneralPage().sendAppToBackground(6);
    }

    @And("User brought back app to foreground")
    public void userBroughtBackAppToForeground() {
        sc.getGeneralPage().bringAppToForeground();
    }

    @Then("User should retain previously added products in cart")
    public void userShouldRetainPreviouslyAddedProductsInCart() {

        int productCountAfterForeground =
                sc.getGeneralPage().getCartItemCount();

        Assert.assertEquals(
                productCountBeforeBackground,
                productCountAfterForeground,
                "Cart item lost after background/foreground"
        );
    }


    /* ---------- SCENARIO 3 ---------- */

    @When("user adds a single product to the cart")
    public void userAddsASingleProductToTheCart() {
        sc.getGeneralPage().scrollAndAddProductByName("Nike Blazer Mid '77", 2);
        sc.getGeneralPage().clickCart();
        cartCountBefore = sc.getGeneralPage().getCartItemCount();
        Assert.assertTrue(cartCountBefore > 0);
    }

    @And("user terminates the app")
    public void userTerminatesTheApp() {
        cartCountAfter =
                sc.getGeneralPage().getCartItemCount();
        sc.getGeneralPage().appTerminated();
    }

    @And("user relaunches the app")
    public void userRelaunchesTheApp() {
        sc.getGeneralPage().appRelaunched();
    }

    @Then("cart data should be retained")
    public void cartDataShouldBeRetained() {
        System.out.println("entering into this method");

        Assert.assertEquals(cartCountAfter, cartCountBefore,
                "Cart data NOT retained after relaunch");
    }


    /* ---------- SCENARIO 4 ---------- */

    @When("User added four products into cart")
    public void userAddedFourProductsIntoCart() {

        sc.getGeneralPage().addProductsToCart(2);
    }

    @Then("validate the added product total price")
    public void validateTheAddedProductTotalPrice() {
        System.out.println("Validating added product total price");
        System.out.println(
                "Cart price elements found = " +
                        sc.getGeneralPage().getCartPriceElements().size()
        );
        double expectedSum =
                sc.getGeneralPage().getCalculatedCartTotal();

        double actualTotal =
                sc.getGeneralPage().getDisplayedCartTotal();

        Assert.assertEquals(
                actualTotal,
                expectedSum,
                0.01,
                "Total price mismatch"
        );
    }

    @And("User click proceed to checkout button")
    public void userClickProceedToCheckoutButton() {
        sc.getGeneralPage().proceedToCheckout();
    }

    @Then("User switch to Webview")
    public void userSwitchToWebview() {
        sc.getGeneralPage().switchToWebView();
    }

    @And("User verifies the title of the page")
    public void userVerifiesTheTitleOfThePage() {
        System.out.println(
                "Page title: " + sc.getGeneralPage().getWebPageTitle()
        );
    }

    @Then("User Return to native app")
    public void userReturnToNativeApp() {
        sc.getGeneralPage().switchToNative();
    }
}