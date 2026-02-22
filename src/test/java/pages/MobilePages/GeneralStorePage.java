package pages.MobilePages;

import Utils.WebViewUtil;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.MobileBasePage;

import java.time.Duration;
import java.util.List;

public class GeneralStorePage extends MobileBasePage {

    /* ---------- FORM SCREEN ---------- */

    @AndroidFindBy(id = "com.androidsample.generalstore:id/spinnerCountry")
    private WebElement dropdown;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/nameField")
    private WebElement nameField;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/btnLetsShop")
    private WebElement submitButton;


    /* ---------- PRODUCT LIST ---------- */

    @AndroidFindBy(id = "com.androidsample.generalstore:id/appbar_btn_cart")
    private WebElement cartButton;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/productAddCart")
    private List<WebElement> addToCartButtons;


    /* ---------- CART SCREEN ---------- */

    @AndroidFindBy(id = "com.androidsample.generalstore:id/productPrice")
    private List<WebElement> cartProductPrices;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/productName")
    private List<WebElement> cartProducts;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/totalAmountLbl")
    private WebElement totalAmountLabel;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/btnProceed")
    private WebElement proceedButton;


    /* ---------- APP ACTIONS ---------- */

    public void Applaunch() {
        launchApp();
    }

    public void formSubmit() {
        waitFor();
        click(dropdown, "Country dropdown clicked");
        scrollAndClick(driver, "India", 25);
        sendKeys(nameField, "srinath");
        click(submitButton, "Submit button clicked");
    }


    public void scrollAndAddProductByName(String productName, int maxScrolls) {

        for (int scroll = 0; scroll < maxScrolls; scroll++) {


            for (int i = 0; i < cartProducts.size(); i++) {

                String nameOnScreen =
                        cartProducts.get(i).getText().trim();

                if (nameOnScreen.equalsIgnoreCase(productName.trim())) {

                    addToCartButtons.get(i).click();

                    //  Small wait to allow RecyclerView to refresh
                    waitFor();
                    return;
                }
            }

            scrollDown();
        }

        throw new RuntimeException(
                "Product '" + productName + "' not found after scrolling"
        );
    }




    public void clickCart() {
        click(cartButton, "Cart clicked");
    }


    /* ---------- CART VALIDATION ---------- */

    public int getCartItemCount() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(totalAmountLabel));

        List<WebElement> items = driver.findElements(
                AppiumBy.id("com.androidsample.generalstore:id/productName")
        );

        return Math.toIntExact(items.stream()
                .map(e -> e.getText().trim())
                .distinct()
                .count());
    }
    public List<WebElement> getCartPriceElements() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                AppiumBy.id("com.androidsample.generalstore:id/productPrice"),
                0
        ));

        return driver.findElements(
                AppiumBy.id("com.androidsample.generalstore:id/productPrice")
        );
    }
    public double getCalculatedCartTotal() {

        double sum = 0;

        for (WebElement price : getCartPriceElements()) {
            sum += Double.parseDouble(
                    price.getText().replace("$", "").trim()
            );
        }

        return sum;
    }

    public double getDisplayedCartTotal() {
        return Double.parseDouble(
                totalAmountLabel.getText().replace("$", "").trim()
        );
    }







    /* ---------- ADD N PRODUCTS ---------- */

    public void addProductsToCart(int count) {

        int added = 0;

        while (added < count) {

            for (WebElement button : addToCartButtons) {

                if (button.getText().equalsIgnoreCase("ADD TO CART")) {
                    button.click();
                    added++;

                    if (added == count) {
                        return;
                    }
                }
            }
            scrollDown();
        }
    }


    /* ---------- CHECKOUT ---------- */

    public void proceedToCheckout() {
        click(proceedButton, "Proceed button clicked");
    }


    /* ---------- WEBVIEW ---------- */

    public void switchToWebView() {
        new WebViewUtil(driver).switchToWebView();
    }

    public void switchToNative() {
        new WebViewUtil(driver).switchToNative();
        appRelaunched();
    }

    public String getWebPageTitle() {
        return driver.getTitle();
    }
}