package pages;

import DriverFactory.DriverManager;
import Utils.ConfigReader;
import Utils.TestUtils;


import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.InteractsWithApps;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;


public class MobileBasePage {
    TestUtils utils = new TestUtils();
    protected AppiumDriver driver;

    protected WebDriverWait wait;

    public MobileBasePage() {
        if (!"mobile".equalsIgnoreCase(ConfigReader.get("platform"))) {
            throw new IllegalStateException(
                    "MobileBasePage loaded during NON-mobile execution"
            );
        }

        // ASSIGN DRIVER
        this.driver = DriverManager.getMobileDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(2));

        PageFactory.initElements(
                new AppiumFieldDecorator(driver, Duration.ofSeconds(0)),
                this
        );
    }


    public void waitFor() {
        try {
            Thread.sleep(6000);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }



    boolean isAndroid() {
        return "android".equalsIgnoreCase(ConfigReader.get("mobileOS"));
    }

    boolean isIOS() {
        return "ios".equalsIgnoreCase(ConfigReader.get("mobileOS"));
    }



    protected void launchApp() {
        Map<String, Object> args = new HashMap<>();
        args.put("appId", ConfigReader.get("androidAppPackage"));
        driver.executeScript("mobile: activateApp", args);
    }


    public void click(WebElement e, String msg) {
        //waitForVisibility(e);
        utils.log().info(msg);
        e.click();
    }

    public void waitForVisibility(WebElement e) {
        try {
            new WebDriverWait(DriverManager.getMobileDriver(), Duration.ofSeconds(TestUtils.WAIT)).ignoring(StaleElementReferenceException.class).until(ExpectedConditions.visibilityOf(e));
        } catch (Exception e1) {
            e1.printStackTrace();
        }

    }

    public void sendKeys(WebElement e, String txt) {
       // waitForVisibility(e);
        e.sendKeys(txt);
    }

    public static String getMobileNumber() {
        Random rand = new Random();
        StringBuilder mobileNumber = new StringBuilder("");

        int startDigit = rand.nextInt(4) + 6;
        mobileNumber.append(startDigit);

        for (int i = 0; i < 9; i++) {
            mobileNumber.append(rand.nextInt(9));
        }

        return mobileNumber.toString();
    }

//    public WebElement scrollToElementByText(String visibleText, int i) {
//        String uiAutomatorString = "new UiScrollable(new UiSelector().scrollable(true).instance(0))" +
//                ".scrollIntoView(new UiSelector().textMatches(\"" + visibleText + "\"));";
//        return driver.findElement(AppiumBy.androidUIAutomator(uiAutomatorString));
//    }

    protected WebElement findElementFast(By locator, int seconds) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
        try {
            return driver.findElement(locator);
        } finally {
            driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        }
    }

//    public void scrollUntilExactTextFoundAndClick(String text, int maxScrolls) {
//
//        By locator = AppiumBy.androidUIAutomator(
//                "new UiSelector().text(\"" + text + "\")"
//        );
//
//        for (int i = 0; i < maxScrolls; i++) {
//            try {
//                WebElement el = findElementFast(locator, 1); // ⭐ 1 second max
//                el.click();
//                return;
//            } catch (Exception e) {
//                driver.findElement(
//                        AppiumBy.androidUIAutomator(
//                                "new UiScrollable(new UiSelector().scrollable(true))" +
//                                        ".setMaxSearchSwipes(15)" +   // ⭐ one swipe only
//                                        ".scrollForward()"
//                        )
//                );
//            }
//        }
//
//        throw new RuntimeException(
//                "Text '" + text + "' not found after " + maxScrolls + " scrolls"
//        );
//    }

//    public void swipeUntilTextFoundAndClick(String text, int maxSwipes) {
//
//        By textLocator = AppiumBy.androidUIAutomator(
//                "new UiSelector().text(\"" + text + "\")"
//        );
//
//        Dimension size = driver.manage().window().getSize();
//
//        int startX = size.width / 2;
//        int startY = (int) (size.height * 0.75);
//        int endY   = (int) (size.height * 0.25);
//
//        for (int i = 0; i < maxSwipes; i++) {
//
//            // Check if text is visible
//            if (!driver.findElements(textLocator).isEmpty()) {
//                driver.findElement(textLocator).click();
//                return;
//            }
//
//            //  Swipe UP on screen
//            driver.executeScript("mobile: swipeGesture", Map.of(
//                    "left", startX,
//                    "top", endY,
//                    "width", 1,
//                    "height", startY - endY,
//                    "direction", "up",
//                    "percent", 0.7
//            ));
//        }
//
//        throw new RuntimeException(
//                "Text '" + text + "' not found after " + maxSwipes + " swipes"
//        );
//    }



    public static void scrollAndClick(AppiumDriver driver, String text, int maxScrolls) {

        for (int i = 0; i < maxScrolls; i++) {

            List<WebElement> elements = driver.findElements(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().text(\"" + text + "\")"
                    )
            );

            if (!elements.isEmpty()) {
                elements.get(0).click();   // click once found
                return;
            }

            Map<String, Object> params = new HashMap<>();
            params.put("left", 100);
            params.put("top", 400);
            params.put("width", 800);
            params.put("height", 1000);
            params.put("direction", "down");
            params.put("percent", 0.9);
            driver.executeScript("mobile: scrollGesture", params);
        }

        throw new RuntimeException("Element with text '" + text + "' not found after scrolling");
    }




//    public void scrollToProduct(String productName) {
//        driver.findElement(
//                AppiumBy.androidUIAutomator(
//                        "new UiScrollable(new UiSelector().scrollable(true))" +
//                                ".setMaxSearchSwipes(5)" +
//                                ".scrollIntoView(new UiSelector().text(\"" + productName + "\"))"
//                )
//        );
//    }

//    public void swipeUntilProductVisible(AppiumDriver driver, String partialText, int maxScrolls) {
//
//        for (int i = 0; i < maxScrolls; i++) {
//
//            List<WebElement> elements = driver.findElements(
//                    AppiumBy.androidUIAutomator(
//                            "new UiSelector().text(\""+ partialText + "\")"
//                    )
//            );
//
//            if (!elements.isEmpty()) {
//                elements.get(0).click();   // click once found
//                return;
//            }
//
//            Map<String, Object> params = new HashMap<>();
//            params.put("left", 100);
//            params.put("top", 400);
//            params.put("width", 800);
//            params.put("height", 1000);
//            params.put("direction", "down");
//            params.put("percent", 0.9);
//
//            driver.executeScript("mobile: scrollGesture", params);
//        }
//
//        throw new RuntimeException("Element with text '" + partialText + "' not found after scrolling");
//
//
//    }
//
//
//    public void addProductToCart(String productName) {
//
//        WebElement addToCartBtn = driver.findElement(By.xpath(
//                "//android.widget.TextView[@text='" + productName + "']" +
//                        "/following-sibling::android.widget.LinearLayout" +
//                        "//android.widget.TextView[@resource-id='com.androidsample.generalstore:id/productAddCart']"
//        ));
//
//        addToCartBtn.click();
//    }

    // MobileBasePage.java
    protected void scrollUntilTextVisible(
            String expectedText,
            List<WebElement> elements,
            int maxScrolls) {

        for (int scroll = 0; scroll < maxScrolls; scroll++) {

            for (WebElement element : elements) {
                if (element.getText().trim()
                        .equalsIgnoreCase(expectedText.trim())) {
                    return;
                }
            }
            scrollDown();
        }

        throw new RuntimeException(
                "Element with text '" + expectedText + "' not found after scrolling"
        );
    }

    protected void scrollDown() {
        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollForward()"
                )
        );
    }


    public void sendAppToBackground(int seconds) {
        ((InteractsWithApps) driver)
                .runAppInBackground(Duration.ofSeconds(seconds));
    }

    public void bringAppToForeground() {
        if (isAndroid()) {
            ((AndroidDriver) driver).activateApp(
                    ConfigReader.get("androidAppPackage")
            );
        }
    }

    public void appTerminated(){
        ((InteractsWithApps) driver)
                .terminateApp(ConfigReader.get("androidAppPackage"));
    }

    public void appRelaunched(){
        ((InteractsWithApps) driver)
                .activateApp(ConfigReader.get("androidAppPackage"));
    }


    public void closeApp() {

        InteractsWithApps app =
                (InteractsWithApps) DriverManager.getMobileDriver();

        if (isAndroid()) {
            app.terminateApp(ConfigReader.get("androidAppPackage"));
        } else if (isIOS()) {
            app.terminateApp(ConfigReader.get("iOSBundleId"));
        } else {
            throw new RuntimeException("Unsupported mobileOS");
        }
    }
}



//    protected AppiumDriver driver;
//    private static final ThreadLocal<TestContext> threadLocal;
//
//    static {
//        threadLocal = ThreadLocal.withInitial(TestContext::new);
//        setThreadLocalValue(new TestContext());
//    }
//    public static void waitFor(){
//        try{
//            Thread.sleep(4000);
//        }catch (Exception e){
//            e.printStackTrace();
//        }
//    }
//
//    public void scrollToElementBackward(String xpath) {
//        boolean elementVisible = false;
//
//        while (!elementVisible) {
//            try {
//
//                String uiAutomatorString = "new UiScrollable(new UiSelector().scrollable(true).instance(0))" +
//                        ".scrollBackward();";
//                driver.findElement(AppiumBy.androidUIAutomator(uiAutomatorString));
//
//
//                WebElement element = driver.findElement(By.xpath(xpath));
//                if (element.isDisplayed()) {
//                    elementVisible = true;
//                }
//            } catch (NoSuchElementException e)
//            {
//                e.printStackTrace();
//
//            }
//        }
//    }
//
//
//    public static String fromDate;
//    //public AndroidDriver driver;
//
//
//    public static TestContext getThreadLocalValue() {
//        return threadLocal.get();
//    }
//
//    public static void setThreadLocalValue(TestContext value) {
//        threadLocal.set(value);
//    }
//

//
//
////    public void pressDeviceBackButton() throws InterruptedException {
////        Thread.sleep(2000);
////        ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.BACK));
////    }
//
////    public void disableNotifications() {
////        String packageName = new ConfigLoader().getProperty("androidAppPackage");
////        try {
////
////            // Execute the ADB shell command to disable notifications
////            driver.executeScript("mobile: shell", ImmutableMap.of(
////                    "command", "appops",
////                    "args", List.of("set", packageName, "POST_NOTIFICATION", "ignore")
////            ));
////            System.out.println("Notifications disabled for package: " + packageName);
////        } catch (Exception e) {
////            System.out.println("Failed to disable notifications for package: " + packageName);
////            e.printStackTrace();
////        }
////    }
//
//

//
//
//    public void waitForElementToBeClickable(WebElement e) {
////        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TestUtils.WAIT));
////        wait.until(ExpectedConditions.elementToBeClickable(e));
//
//        try {
//            new WebDriverWait(driver, Duration.ofSeconds(TestUtils.WAIT)).ignoring(StaleElementReferenceException.class, WebDriverException.class).until(ExpectedConditions.visibilityOf(e));
//        } catch (Exception exp) {
//                exp.printStackTrace();
//        }
//    }
//
//
//    public void waitForVisibility(By e) {
//
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TestUtils.WAIT));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(e));
//    }
//    public void clearAppDataViaSettings(AppiumDriver driver, String appPackage) {
//        try {
//            System.out.println("🔄 Opening settings for: " + appPackage);
//            driver.executeScript("mobile: shell", Map.of(
//                    "command", "am start",
//                    "args", List.of("-a", "android.settings.APPLICATION_DETAILS_SETTINGS", "-d", "package:" + appPackage)
//            ));
//            Thread.sleep(3000);
//
//            // Scroll and open "Storage & cache"
//            driver.findElement(AppiumBy.androidUIAutomator(
//                    "new UiScrollable(new UiSelector().scrollable(true))"
//                            + ".setMaxSearchSwipes(10)"
//                            + ".scrollTextIntoView(\"Storage usage\")"
//            )).click();
//            Thread.sleep(1500);
//
//            // Tap "Clear storage" or "Clear data"
//            try {
//                driver.findElement(AppiumBy.xpath("//android.widget.Button[contains(@text,'Clear storage')]")).click();
//            } catch (Exception e) {
//                driver.findElement(AppiumBy.xpath("//android.widget.Button[contains(@text,'Clear data')]")).click();
//            }
//            Thread.sleep(1000);
//
//            // Confirm
//            driver.findElement(AppiumBy.id("android:id/button1")).click();
//            System.out.println("✅ Cleared app data successfully!");
//
//            // Relaunch app
//            driver.executeScript("mobile: shell", Map.of(
//                    "command", "monkey",
//                    "args", List.of("-p", appPackage, "-c", "android.intent.category.LAUNCHER", "1")
//            ));
//            System.out.println("🚀 App relaunched successfully.");
//
//        } catch (Exception e) {
//            System.out.println("⚠️ Failed to clear data: " + e.getMessage());
//        }
//    }
//
//    public void clearAppPackage(String packageName) {
//      //  ((AndroidDriver)driver).runAppInBackground(Duration.ofSeconds(3));
//
////        Process process = Runtime.getRuntime().exec("adb shell pm clear com.android.chrome");
////        ProcessBuilder pb = new ProcessBuilder("adb", "shell", "pm", "clear", "jodii.app");
////        pb.redirectErrorStream(true);
////        Process process = pb.start();
////        process.waitFor();
//        try {
//            System.out.println("🔄 Clearing app data for package: jodii.app");
//            ProcessBuilder pb = new ProcessBuilder("adb", "shell", "pm", "clear", packageName);
//            pb.redirectErrorStream(true);
//            Process process = pb.start();
//            process.waitFor();
//            System.out.println("✅ App data cleared successfully.");
//            waitFor();
//        } catch (Exception e) {
//            System.out.println("⚠️ Failed to clear app data: " + e.getMessage());
//        }
//    }
//
//    public void clearAppAndShowSplash(AppiumDriver driver, String packageName, String splashActivity) {
//        try {
//            System.out.println("🔄 Clearing app data for: " + packageName);
//
//            // 1️⃣ Force-stop (to make sure app is closed)
//            new ProcessBuilder("adb", "shell", "am", "force-stop", packageName).start().waitFor();
//
//            // 2️⃣ Clear app data
//            new ProcessBuilder("adb", "shell", "pm", "clear", packageName).start().waitFor();
//
//            // 3️⃣ Explicitly start splash activity
//            new ProcessBuilder("adb", "shell", "am", "start", "-n", packageName + "/" + splashActivity).start().waitFor();
//
//            System.out.println("🚀 Splash activity opened briefly...");
//
//            // 4️⃣ Wait 2 seconds (so you can see it open)
//            Thread.sleep(2000);
//
//            // 5️⃣ Then close the app immediately
//            new ProcessBuilder("adb", "shell", "am", "force-stop", packageName).start().waitFor();
//
//            System.out.println("✅ App closed after showing splash.");
//        } catch (Exception e) {
//            System.out.println("⚠️ Error while clearing and launching splash: " + e.getMessage());
//        }
//    }
//
//
//
//    public void clear(WebElement e) {
//        waitForVisibility(e);
//        e.clear();
//    }
//
//    public boolean isElementDisplayed(WebElement e) {
//
//        waitForVisibility(e);
//        return e.isDisplayed();
//    }
//
//
//    public void click(WebElement e) {
//        waitForVisibility(e);
//        e.click();
//    }
//
//    public void click(WebElement e, String msg) {
//        waitForVisibility(e);
//        utils.log().info(msg);
//        e.click();
//    }
//
//    public void doubleclick(WebElement e, String msg) {
//        Actions a = new Actions(driver);
//        waitForVisibility(e);
//        utils.log().info(msg);
//        a.doubleClick(e).build().perform();
//    }
//
//    public void click(By e, String msg) {
//        waitForVisibility(e);
//        utils.log().info(msg);
//        driver.findElement(e).click();
//    }
//
//

//
//    private final PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
//
//    public void tapOnScreen(int x, int y) {
//        Sequence tap = new Sequence(finger, 1);
//        tap.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), x, y));
//        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
//        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
//        driver.perform(Arrays.asList(tap));
//    }
//
//
//    public void sendKeys(WebElement e, String txt, String msg) {
//        waitForVisibility(e);
//        utils.log().info(msg);
//        e.sendKeys(txt);
//    }
//
//    public String getAttribute(WebElement e, String attribute) {
//        waitForVisibility(e);
//        return e.getAttribute(attribute);
//    }
//
//    public String getAttribute(By e, String attribute) {
//        waitForVisibility(e);
//        return driver.findElement(e).getAttribute(attribute);
//    }
//
////    public String getText(WebElement e, String msg) {
////        waitForVisibility(e);
////        String txt;
////        switch (new GlobalParams().getPlatformName()) {
////            case "Android":
////                txt = getAttribute(e, "text");
////                break;
////            case "iOS":
////                txt = getAttribute(e, "label");
////                break;
////            default:
////                throw new IllegalStateException("Unexpected value: " + new GlobalParams().getPlatformName());
////        }
////        utils.log().info(msg + txt);
////        return txt;
////    }
//
//    public void waitForpresenceOfElementLocated(String id) {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TestUtils.WAIT));
//        WebElement element = wait.until(presenceOfElementLocated(By.id(id)));
//    }
//
//    public void waitForpresenceOfElementLocatedByAccessabilityID(String id) {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TestUtils.WAIT));
//        WebElement element = wait.until(presenceOfElementLocated(AppiumBy.accessibilityId(id)));
//    }
//
//    public void waitForpresenceOfElementLocatedByID(String id) {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TestUtils.WAIT));
//        WebElement element = wait.until(presenceOfElementLocated(AppiumBy.id(id)));
//    }
//
//    public void waitForpresenceOfElementLocatedByXpath(String xpath) {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TestUtils.WAIT));
//        WebElement element = wait.until(presenceOfElementLocated(By.xpath(xpath)));
//    }
//
//    public void doubleClick(WebElement e, String msg) {
//        ((JavascriptExecutor) driver).executeScript("mobile: doubleClickGesture", ImmutableMap.of(
//                "elementId", ((RemoteWebElement) e).getId()
//
//        ));
//        utils.log().info(msg);
//    }
//
////    public String getText(By e, String msg) {
////        String txt;
////        switch (new GlobalParams().getPlatformName()) {
////            case "Android":
////                txt = getAttribute(e, "text");
////                break;
////            case "iOS":
////                txt = getAttribute(e, "label");
////                break;
////            default:
////                throw new IllegalStateException("Unexpected value: " + new GlobalParams().getPlatformName());
////        }
////        utils.log().info(msg + txt);
////        return txt;
////    }
//

//
//
////    public void launchApp() throws Exception {
////
////        switch (new GlobalParams().getPlatformName()) {
////            case "Android":
////
////                ((InteractsWithApps) driver).activateApp(driver.getCapabilities().
////                        getCapability("appPackage").toString());
////                break;
////            case "iOS":
////                ((InteractsWithApps) driver).activateApp(driver.getCapabilities().
////                        getCapability("bundleId").toString());
////        }
////    }
//    public void scrollToElementWithCustomSelector(String selector) {
//        driver.findElement(AppiumBy.androidUIAutomator(
//                "new UiScrollable(new UiSelector().scrollable(true))" +
//                        ".scrollIntoView(" + selector + ")"
//        ));
//    }
//
//
//    public WebElement andScrollToElementUsingUiScrollable(String childLocAttr, String childLocValue) {
//        return driver.findElement(AppiumBy.androidUIAutomator(
//                "new UiScrollable(new UiSelector()" + ".scrollable(true)).scrollIntoView("
//                        + "new UiSelector()." + childLocAttr + "(\"" + childLocValue + "\"));"));
//    }
//
//    public WebElement horizontalScroll(String text) {
//        return driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().resourceIdMatches(\\\"com.saverone.app:id/tab_layout\\\").scrollable(true)).scrollIntoView(new UiSelector().text(\\\"\"+textToSearch+\"\\\"))"));
//    }
//    public WebElement verticalScroll(String text) {
//        return driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().resourceIdMatches(\\\"com.saverone.app:id/tab_layout\\\").scrollable(true)).scrollIntoView(new UiSelector().text(\\\"\"+textToSearch+\"\\\"))"));
//    }
//
//
//    public WebElement scrollToElementByAccessibilityId(String accessibilityId) {
//        String uiAutomatorString = "new UiScrollable(new UiSelector().scrollable(true).instance(0))" +
//                ".scrollIntoView(new UiSelector().description(\"" + accessibilityId + "\"));";
//        return driver.findElement(AppiumBy.androidUIAutomator(uiAutomatorString));
//    }
//
////    public WebElement scrollToElementByXPath1(String text) {
////        String uiAutomatorString = "new UiScrollable(new UiSelector().scrollable(true).instance(0))" +
////                ".scrollIntoView(new UiSelector().textMatches(\"" + text + "\"));";
////        return driver.findElement(AppiumBy.androidUIAutomator(uiAutomatorString));
////    }
//
//    public WebElement scrollToElementByXPath1(String xpath) {
//        String uiAutomatorString = "new UiScrollable(new UiSelector().scrollable(true).instance(0)).setAsVerticalList()" +
//                ".scrollIntoView(new UiSelector().textMatches(\"" + xpath + "\"));";
//        return driver.findElement(AppiumBy.androidUIAutomator(uiAutomatorString));
//
//
//    }
//
//    public WebElement scrollToTextAndWait(String visibleText) {
//        String uiAutomatorString = "new UiScrollable(new UiSelector().scrollable(true).instance(0))" +
//                ".setAsVerticalList().scrollIntoView(new UiSelector().text(\"" + visibleText + "\"));";
//
//        driver.findElement(AppiumBy.androidUIAutomator(uiAutomatorString));
//
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@text,'" + visibleText + "')]")));
//    }
//
//
//    public void scrollToTextUsingMobileScroll(AppiumDriver driver, String text) {
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        HashMap<String, Object> scrollObject = new HashMap<>();
//        scrollObject.put("strategy", "text");
//        scrollObject.put("selector", text);
//        scrollObject.put("direction", "down");
//        scrollObject.put("maxSwipes", 12);
//        js.executeScript("mobile: scroll", scrollObject);
//    }
//
//
//

//
//    public WebElement scrollToElementByText(String visibleText, int maxScrolls) {
//        for (int i = 0; i < maxScrolls; i++) {
//            try {
//                // Try to find the element by text (no scroll)
//                return driver.findElement(AppiumBy.androidUIAutomator(
//                        "new UiSelector().text(\"" + visibleText + "\")"));
//            } catch (NoSuchElementException e) {
//                // If not found, scroll forward
//                try {
//                    driver.findElement(AppiumBy.androidUIAutomator(
//                            "new UiScrollable(new UiSelector().scrollable(true).instance(0)).scrollForward()"));
//                } catch (Exception scrollException) {
//                    // Scroll failed (end of list?)
//                    break;
//                }
//            }
//        }
//        throw new NoSuchElementException("Element with text '" + visibleText + "' not found after " + maxScrolls + " scrolls.");
//    }
//
//
//
//
//
//
//    public WebElement scrollToElementByTextContains(String text) {
//        String uiAutomatorString =
//                "new UiScrollable(new UiSelector().scrollable(true).instance(0))" +
//                        ".setAsVerticalList()" +
//                        ".scrollIntoView(new UiSelector().textContains(\"" + text + "\"))";
//        return driver.findElement(AppiumBy.androidUIAutomator(uiAutomatorString));
//    }
//
//
//    public void waitForElementToBeInteractable(WebElement e) {
//        boolean displayed = false;
//        int repeat = 0;
//        while (repeat < 5) {
//            try {
//                waitForElementToBeClickable(e);
//                displayed = true;
//                break;
//
//            } catch (StaleElementReferenceException exception) {
//                exception.printStackTrace();
//            }
//
//            repeat++;
//
//        }
//        new TestUtils().log().info("Repeated count :" + repeat);
//
//    }
//
//
//    public boolean find(final WebElement element, int timeout) {
//        try {
//            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
//            return wait.until(new ExpectedCondition<Boolean>() {
//                @Override
//                public Boolean apply(WebDriver driver) {
//                    return element.isDisplayed();
//                }
//            });
//        } catch (Exception e) {
//            return false;
//        }
//    }
//
//    public boolean find(final By element, int timeout) {
//        try {
//            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
//            return wait.until(new ExpectedCondition<Boolean>() {
//                @Override
//                public Boolean apply(WebDriver driver) {
//                    return driver.findElement(element).isDisplayed();
//                }
//            });
//        } catch (Exception e) {
//            return false;
//        }
//    }
//
//    public void swipe(WebElement e, String Direction) {
//        waitForVisibility(e);
//        ((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
//                "elementId", ((RemoteWebElement) e).getId(),
//                "direction", Direction,
//                "percent", 1
//        ));
//    }
//
//    public void swipeSlowly(WebElement e, String Direction, double percentage) {
//        waitForVisibility(e);
//        ((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
//                "elementId", ((RemoteWebElement) e).getId(),
//                "direction", Direction,
//                "percent", 1
//        ));
//    }
//
//    public void actions(WebElement e, String txt) {
//        Actions a = new Actions(driver);
//        a.sendKeys(e, txt, Keys.DOWN, Keys.ENTER).build().perform();
//    }
//
//    public void moveToElementAndClick(WebElement e,String txt)
//    {
//        Actions a = new Actions(driver);
//        a.sendKeys(txt).sendKeys(Keys.DOWN).sendKeys(Keys.ENTER).perform();
//    }
//
//
//    public void hiderKeyboard() {
//        try {
//            AndroidDriver androidDriver = (AndroidDriver) driver;
//
//            androidDriver.hideKeyboard();
//        } catch (Exception e) {
//            HashMap<String, String> args = new HashMap<>();
//            args.put("key", "Hide");
//            driver.executeScript("mobile: performEditorAction", args);
//        }
//    }
//
//    public void clickWithRetry(WebElement e) {
//        int attempts = 0;
//        while (attempts < 3) {
//            try {
//                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TestUtils.WAIT));
//                WebElement element = wait.until(ExpectedConditions.elementToBeClickable(e));
//                element.click();
//                break;
//            } catch (StaleElementReferenceException exception) {
//
//            }
//            attempts++;
//        }
//    }
//
//
//    public void tap(int x, int y) {
//        Sequence tap = new Sequence(finger, 1);
//        tap.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), x, y));
//        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
//        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
//        driver.perform(Arrays.asList(tap));
//    }
//
//
//    public void swipe(String direction) {
//        // Java
//        ((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
//                "left", 100, "top", 100, "width", 200, "height", 200,
//                "direction", direction,
//                "percent", 0.75
//        ));
//    }
//
//
//    public String getFirstName() {
//        Faker faker = new Faker();
//        String randomName = faker.name().firstName();
//        return randomName;
//    }
//
//    public String getAddress() {
//        Faker faker = new Faker();
//        String address = faker.address().fullAddress();
//        return address;
//    }
//
//    public String getLastName() {
//        Faker faker = new Faker();
//        String randomName = faker.name().lastName();
//        return randomName;
//    }
//
//    public static String generateRandomEmailId() {
//        String allowedChars = "abcdefghijklmnopqrstuvwxyz0123456789";
//        int localPartMaxLength = 15;
//        String domain = "@asia.com";
//
//        Random random = new Random();
//        StringBuilder sb = new StringBuilder();
//
//        int localPartLength = Math.min(localPartMaxLength - domain.length(), 10); // Ensure local part is within limits
//        for (int i = 0; i < localPartLength; i++) {
//            int index = random.nextInt(allowedChars.length());
//            sb.append(allowedChars.charAt(index));
//        }
//
//        sb.append(domain);
//
//        return sb.toString();
//    }
//

//
//    public void fromDate(String date, WebElement prev, WebElement next, String dateType) {
//        int CformattedDate1 = 0;
//        DateTimeFormatter outputFormatter1 = null;
//        int month = 0;
//
//        if (dateType.equals("FROM")) {
//            fromDate = date;
//            LocalDate currentDate = LocalDate.now();
//            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM");
//            CformattedDate1 = Integer.parseInt(currentDate.format(formatter).split("-")[1]);
//        } else if (dateType.equals("To")) {
//            DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
//            LocalDate date1 = LocalDate.parse(fromDate, inputFormatter);
//            outputFormatter1 = DateTimeFormatter.ofPattern("dd-MM");
//            String formattedDate = date1.format(outputFormatter1);
//            CformattedDate1 = Integer.parseInt(date1.format(outputFormatter1).split("-")[1]);
//        }
//
//
//        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
//        LocalDate date1 = LocalDate.parse(date, inputFormatter);
//        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd-MM");
//        String formattedDate = date1.format(outputFormatter);
//        month = Integer.parseInt(formattedDate.split("-")[1]);
//
//
//        if (CformattedDate1 != month) {
//            if (CformattedDate1 > month) {
//
//                for (int i = CformattedDate1; i > month; i--) {
//                    try {
//                        Thread.sleep(1000);
//                    } catch (InterruptedException e) {
//                        throw new RuntimeException(e);
//                    }
//                    click(prev);
//                }
//            }
//            if (CformattedDate1 < month) {
//
//                for (int i = month; i > CformattedDate1; i--) {
//                    click(next);
//                }
//            }
//        }
//    }
//
//    public void performScrollUsingSequence(int startX, int startY, int endX, int endY) {
//        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "first-finger");
//        Sequence sequence = new Sequence(finger, 0)
//                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY))
//                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
//                .addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), endX, endY))
//                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
//
//        driver.perform(Collections.singletonList(sequence));
//    }
//
//    public String dynamicLocators(String path, String value) {
//        return String.format(path, value);
//    }
//
//    public void scrollInToView() {
//        driver.findElement(AppiumBy.androidUIAutomator("UiSelector().scrollable(true).instance(0)))"));
//
//
//    }
//
//    public void scrollAndClick(WebElement element, String value) {
//
//        if (!isDisplayed(element)) {
//            scrollToElementByAccessibilityId(value);
//            click(element);
//        } else {
//            click(element);
//        }
//    }
//
////    public void scrollAndClickBy(By element, String value) {
////        try {
////
////            if (!isDisplayed(driver.findElement(element))) {
////                scrollToElementByXPath1(value);
////            } else {
////                click(element, "");
////            }
////        } catch (Exception e) {
////            e.printStackTrace();
////        }
////    }
//
//    public String generateRandomVehicleNumberKA() {
//        StringBuilder vehicleNumber = new StringBuilder();
//
//        // State code
//        vehicleNumber.append("KA");
//        vehicleNumber.append(generateRandomDigits(2));
//        // Two alphabetic characters (XX)
//        vehicleNumber.append(generateRandomAlphabets(2));
//
//        // Two numeric digits (NN)
//        //vehicleNumber.append("-");
//
//
//        // Four numeric digits (XXXX)
//        //vehicleNumber.append("-");
//        vehicleNumber.append(generateRandomDigits(4));
//
//        return vehicleNumber.toString();
//    }
//
//    private static String generateRandomAlphabets(int length) {
//        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
//        StringBuilder sb = new StringBuilder();
//
//        Random random = new Random();
//        for (int i = 0; i < length; i++) {
//            sb.append(characters.charAt(random.nextInt(characters.length())));
//        }
//
//        return sb.toString();
//    }
//
//    // Function to generate random digits of specified length
//    public static String generateRandomDigits(int length) {
//        String digits = "0123456789";
//        StringBuilder sb = new StringBuilder();
//
//        Random random = new Random();
//        for (int i = 0; i < length; i++) {
//            sb.append(digits.charAt(random.nextInt(digits.length())));
//        }
//
//        return sb.toString();
//    }
//
//    public void closeAndRelaunch() throws Exception {
//        Thread.sleep(3000);
//        ((AndroidDriver) driver).terminateApp(new ConfigLoader().getProperty("androidAppPackage"));
//
//        Thread.sleep(1000);
//        ((AndroidDriver) driver).activateApp(new ConfigLoader().getProperty("androidAppPackage"));
//
//
//    }
//
//    public boolean isDisplayed(WebElement element) {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
//        try {
//
//            wait.until(ExpectedConditions.visibilityOf(element));
//            return element.isDisplayed();
//
//        } catch (Exception e) {
//            new TestUtils().log().info("element not found");
//            return false;
//        }
//        //return false;
//    }
//
//    public boolean isDisplayed(By element) {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
//        try {
//
//            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(element));
//            return driver.findElement(element).isDisplayed();
//
//        } catch (Exception e) {
//            new TestUtils().log().info("element not found");
//        }
//        return false;
//    }
//
//
//    public void clickAgain(WebElement element) {
//        for (int i = 0; i < 3; i++) {
//            try {
//                click(element);
//                Thread.sleep(500);
//                if (element.isDisplayed()) {
//                    click(element);
//
//                }
//
//            } catch (Exception e) {
//                new TestUtils().log().info("The click is successfull");
//                break;
//            }
//        }
//    }
//
//    public void actionClick(WebElement element) {
//        waitForVisibility(element);
//        Actions actions = new Actions(driver);
//        actions.click(element).perform();
//    }
//
//    public void uploadFile(String file) {
//        try {
//            //String filePath = "/sdcard/Download/232434.xlsx";
//
//            String localFilePath = file;
//            String deviceFilePath = new ConfigLoader().getProperty("DEVICE_FILE_PATH").replaceAll("/", File.separator);
//
//            String uploadCommand = String.format("adb push %s %s", localFilePath, deviceFilePath);
//            Runtime.getRuntime().exec(uploadCommand);
//
//
//            Thread.sleep(3000);
//
//        } catch (Exception e) {
//
//        }
//    }
//
//    public void deleteFiles(String fileName) {
//
//        try {
//            String adbCmd = "adb shell rm /storage/emulated/0/Download/" + fileName;
//            Process process = Runtime.getRuntime().exec(adbCmd);
//            process.waitFor();
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    public boolean verifyDownloadedFile(String fileName) {
//        boolean result = false;
//        try {
//            String adbCmd = "adb shell ls /storage/emulated/0/Download/" + fileName;
//            Process process = Runtime.getRuntime().exec(adbCmd);
//            process.waitFor();
//            if (process.exitValue() == 0) {
//                result = true;
//            }
//        } catch (Exception e) {
//
//        }
//        return result;
//    }
//
//    public String getBrandName() {
//        String brandName = null;
//        try {
//            String adbCmd = "adb shell getprop ro.product.brand";
//            Process process = Runtime.getRuntime().exec(adbCmd);
//            process.waitFor();
//
//            // Read command output
//            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
//            brandName = reader.readLine();
//
//            // Close streams
//            reader.close();
//            process.destroy();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return brandName;
//    }
//
//    public String generateRandomMobileNumber() {
//        Random random = new Random();
//        int firstDigit = 7 + random.nextInt(4); // Generates a random number between 7 and 10 (exclusive)
//        int remainingDigits = 10000000 + random.nextInt(90000000); // Generates an 8-digit random number
//
//        // Format the number as a mobile number
//        String mobileNumber = String.format("%d%d", firstDigit, remainingDigits);
//
//        return mobileNumber + "1";
//    }
//
//    public String generateRandomGSTIN() {
//        Random rand = new Random();
//
//        String stateCode = String.format("%02d", rand.nextInt(37));
//
//        StringBuilder panNumber = new StringBuilder();
//        panNumber.append((char) (rand.nextInt(26) + 'A'));
//        for (int i = 0; i < 4; i++) {
//            panNumber.append((char) (rand.nextInt(26) + 'A'));
//        }
//        panNumber.append(rand.nextInt(10));
//
//        String entityCode = String.format("%02d", rand.nextInt(100));
//
//        String gstinWithoutChecksum = stateCode + panNumber.toString() + entityCode;
//        int[] weights = {1, 2, 1, 2, 1, 2, 1, 2, 1, 2, 1, 2, 1, 2};
//        int total = 0;
//        for (int i = 0; i < gstinWithoutChecksum.length(); i++) {
//            int digit = Character.getNumericValue(gstinWithoutChecksum.charAt(i));
//            total += (digit / 10 + digit % 10) * weights[i];
//        }
//        int checksum = (10 - (total % 10)) % 10;
//
//        return stateCode + panNumber.toString() + entityCode + checksum;
//
//    }
//
//    public String dateFormatter(String dateValue) {
//        String originalDateString = dateValue;
//        String formattedDateString = null;
//        // Define the format of the original date string
//        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
//
//        // Define the desired format
//        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
//
//        try {
//            // Parse the original date string
//            LocalDate date = LocalDate.parse(originalDateString, inputFormatter);
//
//            // Format the date to the desired format
//            formattedDateString = date.format(outputFormatter);
//
//            // Output the result
//
//        } catch (DateTimeParseException e) {
//            // Handle parsing errors
//            System.err.println("Invalid date format: " + e.getMessage());
//        }
//        return formattedDateString;
//    }
//
//    public boolean verifyIfAppIsOpen() {
//        Properties props = new PropertyManager().getProps();
//        String currentPackage = ((AndroidDriver) driver).getCurrentPackage();
//        if (currentPackage.equals(props.getProperty("androidAppPackage"))) {
//            return true;
//        }
//        return false;
//
//    }
//
//    public String currentLocalTime() {
//        LocalTime now = LocalTime.now();
//
//        // Define the formatter for the desired output format
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
//
//        // Format the current LocalTime to a string
//        String formattedTime = now.format(formatter);
//
//        return formattedTime;
//    }
//
//    public String dbDateFormatter(String dateValue) {
//
//        // Input date in ISO format
//        String isoDate = dateValue;
//
//        // Define the input and output formats
//        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
//        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
//
//        // Parse the input date and format it to the desired output format
//        LocalDate date = LocalDate.parse(isoDate, inputFormatter);
//        String formattedDate = date.format(outputFormatter);
//
//        // Output the result
//
//        return formattedDate;
//
//
//    }
//}
