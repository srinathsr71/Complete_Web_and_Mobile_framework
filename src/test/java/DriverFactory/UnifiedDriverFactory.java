//package DriverFactory;
//import MobileUtils.CapabilityManager;
//import Utils.ConfigReader;
//import Utils.ServerManager;
//import io.appium.java_client.android.AndroidDriver;
//import io.appium.java_client.ios.IOSDriver;
//import io.github.bonigarcia.wdm.WebDriverManager;
//import org.openqa.selenium.MutableCapabilities;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.firefox.FirefoxOptions;
//import org.openqa.selenium.remote.RemoteWebDriver;
//import java.net.URL;
//public class UnifiedDriverFactory {
//
//    /**
//     * Create and return RemoteWebDriver (or Appium-derived RemoteWebDriver)
//     * based on platform/gridUrl config.
//     */
//        private UnifiedDriverFactory(){}
//
//        public static RemoteWebDriver createDriver() throws Exception {
//            System.out.println("==== CREATE DRIVER CALLED ====");
//            System.out.println("PLATFORM => " + ConfigReader.get("platform"));
//            System.out.println("MOBILE OS => " + ConfigReader.get("mobileOS"));
//            String platform = ConfigReader.get("platform"); // web or mobile
//            String gridUrl = ConfigReader.get("gridUrl");  // remote hub or blank for local
//            if ("mobile".equalsIgnoreCase(platform)) {
//                return createMobileDriver(gridUrl);
//            } else {
//                return createWebDriver(gridUrl);
//            }
//        }
//
//        private static RemoteWebDriver createWebDriver(String gridUrl) throws Exception {
//            String browser = ConfigReader.get("browser") == null ? "chrome" : ConfigReader.get("browser");
//            if (gridUrl != null && !gridUrl.isBlank()) {
//                MutableCapabilities caps = new MutableCapabilities();
//                caps.setCapability("browserName", browser);
//                // add version/platform if needed via ConfigReader
//                return new RemoteWebDriver(new URL(gridUrl), caps);
//            } else {
//                switch (browser.toLowerCase()) {
//                    case "chrome": {
//                        WebDriverManager.chromedriver().setup();
//                        ChromeOptions options = new ChromeOptions();
//                        if (ConfigReader.getBool("headless", false)) options.addArguments("--headless=new", "window-size=1920,1080");
//                        options.addArguments("--disable-notifications");
//                        RemoteWebDriver local = new ChromeDriver(options);
//                        local.manage().window().maximize();
//                        return local;
//
//
//                    }
//                    case "firefox": {
//                        WebDriverManager.firefoxdriver().setup();
//                        FirefoxOptions fo = new FirefoxOptions();
//                        if (ConfigReader.getBool("headless", false)) fo.addArguments("--headless");
//                        RemoteWebDriver localF = new FirefoxDriver(fo);
//                        localF.manage().window().maximize();
//                        return localF;
//
//                    }
//                    default:
//                        throw new IllegalArgumentException("Unsupported browser: " + browser);
//                }
//            }
//        }
//
//
//private static RemoteWebDriver createMobileDriver(String gridUrl) throws Exception {
//    System.out.println("===== PLATFORM =====> " + ConfigReader.get("platform"));
//    System.out.println("===== MOBILE OS =====> " +ConfigReader.get("mobileOS"));
//    // mobileOS MUST be explicitly provided: android | ios
//    String mobileOS = ConfigReader.get("mobileOS");
//
//    if (mobileOS == null || mobileOS.isBlank()) {
//        throw new RuntimeException(
//                "mobileOS is NOT defined. " +
//                        "Use -DmobileOS=android or -DmobileOS=ios"
//        );
//    }
//
//    CapabilityManager capabilityManager = new CapabilityManager();
//
//    // =========================
//    // GRID / CLOUD EXECUTION
//    // =========================
//    if (gridUrl != null && !gridUrl.isBlank()) {
//
//        MutableCapabilities caps = new MutableCapabilities();
//        caps.setCapability("platformName", mobileOS);
//        caps.setCapability("deviceName", ConfigReader.get("deviceName"));
//
//        System.out.println("GRID DEVICE CONNECTING TO => " + gridUrl);
//        return new RemoteWebDriver(new URL(gridUrl), caps);
//    }
//
//    // =========================
//    // LOCAL APPIUM EXECUTION
//    // =========================
//    String serverUrl = ServerManager.getServerUrl();
//
//    if (serverUrl == null || serverUrl.isBlank()) {
//        throw new RuntimeException(
//                "Appium server URL is NULL. " +
//                        "Ensure startAppium=true and platform=mobile"
//        );
//    }
//
//    System.out.println("LOCAL DEVICE CONNECTING TO => " + serverUrl);
//    System.out.println("MOBILE OS => " + mobileOS.toUpperCase());
//
//    // =========================
//    // ANDROID
//    // =========================
//    if ("android".equalsIgnoreCase(mobileOS)) {
//        return new AndroidDriver(
//                new URL(serverUrl),
//                capabilityManager.androidOptions()
//        );
//    }
//
//    // =========================
//    // IOS
//    // =========================
//    if ("ios".equalsIgnoreCase(mobileOS)) {
//        return new IOSDriver(
//                new URL(serverUrl),
//                capabilityManager.iosOptions()
//        );
//    }
//
//    // =========================
//    // INVALID OS
//    // =========================
//    throw new RuntimeException("Unsupported mobileOS value: " + mobileOS);
//}
//
//
//
//}
//

package DriverFactory;

import MobileUtils.CapabilityManager;
import Utils.ConfigReader;
import Utils.ServerManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;
import java.time.Duration;

public class UnifiedDriverFactory {

    private UnifiedDriverFactory() {}

    /* =========================================================
       ENTRY POINT – CALLED FROM HOOKS
       ========================================================= */
    public static RemoteWebDriver createDriver(boolean noReset) throws Exception {

        System.out.println("==== CREATE DRIVER CALLED ====");
        System.out.println("PLATFORM => " + ConfigReader.get("platform"));
        System.out.println("MOBILE OS => " + ConfigReader.get("mobileOS"));
        System.out.println("NO RESET  => " + noReset);

        String platform = ConfigReader.get("platform"); // web | mobile
        String gridUrl = ConfigReader.get("gridUrl");

        if ("mobile".equalsIgnoreCase(platform)) {
            return createMobileDriver(gridUrl, noReset);
        } else {
            return createWebDriver(gridUrl);
        }
    }

    /* =========================================================
       WEB DRIVER
       ========================================================= */
    private static RemoteWebDriver createWebDriver(String gridUrl) throws Exception {

        String browser = ConfigReader.get("browser") == null
                ? "chrome"
                : ConfigReader.get("browser");

        if (gridUrl != null && !gridUrl.isBlank()) {
            MutableCapabilities caps = new MutableCapabilities();
            caps.setCapability("browserName", browser);
            return new RemoteWebDriver(new URL(gridUrl), caps);
        }

        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                if (ConfigReader.getBool("headless", false)) {
                    chromeOptions.addArguments("--headless=new", "window-size=1920,1080");
                }
                chromeOptions.addArguments("--disable-notifications");
                RemoteWebDriver chrome = new ChromeDriver(chromeOptions);
                chrome.manage().window().maximize();
                return chrome;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (ConfigReader.getBool("headless", false)) {
                    firefoxOptions.addArguments("--headless");
                }
                RemoteWebDriver firefox = new FirefoxDriver(firefoxOptions);
                firefox.manage().window().maximize();
                return firefox;

            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
    }

    /* =========================================================
       MOBILE DRIVER
       ========================================================= */
    private static RemoteWebDriver createMobileDriver(String gridUrl, boolean noReset) throws Exception {

        String mobileOS = ConfigReader.get("mobileOS");

        if (mobileOS == null || mobileOS.isBlank()) {
            throw new RuntimeException(
                    "mobileOS is NOT defined. Use -DmobileOS=android or -DmobileOS=ios"
            );
        }

        CapabilityManager capabilityManager = new CapabilityManager();

        // =========================
        // GRID / CLOUD
        // =========================
        if (gridUrl != null && !gridUrl.isBlank()) {

            MutableCapabilities caps;

            if ("android".equalsIgnoreCase(mobileOS)) {
                caps = capabilityManager.androidOptions(noReset);
            } else {
                caps = capabilityManager.iosOptions(noReset);
            }

            System.out.println("GRID DEVICE CONNECTING TO => " + gridUrl);
            return new RemoteWebDriver(new URL(gridUrl), caps);
        }

        // =========================
        // LOCAL APPIUM
        // =========================
        String serverUrl = ServerManager.getServerUrl();

        if (serverUrl == null || serverUrl.isBlank()) {
            throw new RuntimeException(
                    "Appium server URL is NULL. Ensure startAppium=true"
            );
        }

        System.out.println("LOCAL DEVICE CONNECTING TO => " + serverUrl);
        System.out.println("MOBILE OS => " + mobileOS.toUpperCase());

//        if ("android".equalsIgnoreCase(mobileOS)) {
//            return new AndroidDriver(
//                    new URL(serverUrl),
//                    capabilityManager.androidOptions(noReset)
//            );
//        }
        if ("android".equalsIgnoreCase(mobileOS)) {

            AndroidDriver driver = new AndroidDriver(
                    new URL(serverUrl),
                    capabilityManager.androidOptions(noReset)
            );

            // CRITICAL FIX: disable implicit wait
            driver.manage().timeouts().implicitlyWait(Duration.ZERO);

            return driver;
        }
//        if ("ios".equalsIgnoreCase(mobileOS)) {
//            return new IOSDriver(
//                    new URL(serverUrl),
//                    capabilityManager.iosOptions(noReset)
//            );
//        }
        if ("ios".equalsIgnoreCase(mobileOS)) {

            IOSDriver driver = new IOSDriver(
                    new URL(serverUrl),
                    capabilityManager.iosOptions(noReset)
            );

            //  CRITICAL FIX
            driver.manage().timeouts().implicitlyWait(Duration.ZERO);

            return driver;
        }


        throw new RuntimeException("Unsupported mobileOS value: " + mobileOS);
    }
}
