package MobileUtils;
import Utils.ConfigReader;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.time.Duration;
public class CapabilityManager {

    public UiAutomator2Options androidOptions(boolean noReset) {
            UiAutomator2Options opts = new UiAutomator2Options();
            opts.setPlatformName("Android");
            opts.setAutomationName(ConfigReader.get("androidAutomationName") == null ? "UiAutomator2" : ConfigReader.get("androidAutomationName"));
            opts.setDeviceName(ConfigReader.get("deviceName"));
            opts.setUdid(ConfigReader.get("udid"));
        opts.setApp(System.getProperty("user.dir")+"\\src\\test\\resources\\apps\\General-Store.apk");
//        opts.setCapability(
//                "appium:chromedriverExecutable",
//                System.getProperty("user.dir") + "/src/test/resources/apps/chromedriver.exe"
//        );
        opts.setCapability("appium:chromedriverAutodownload", true);
        opts.setCapability("waitForIdleTimeout", 0);
        opts.setCapability("waitForSelectorTimeout", 0);


        opts.setAppWaitActivity("*"); // VERY IMPORTANT
            opts.setNewCommandTimeout(Duration.ofSeconds(10));
//            opts.setAppPackage(ConfigReader.get("androidAppPackage"));
//            opts.setAppActivity(ConfigReader.get("androidAppActivity"));
//            opts.setNewCommandTimeout(Duration.ofSeconds(ConfigReader.getInt("newCommandTimeout", 600)));
            opts.setNoReset(noReset);
//            opts.setFullReset(!noReset);
        opts.setFullReset(false);

// Optional but recommended
        opts.setAutoGrantPermissions(true);
            return opts;
        }

    public XCUITestOptions iosOptions(boolean noReset) {

        String bundleId = ConfigReader.get("iOSBundleId");

        if (bundleId == null || bundleId.isBlank()) {
            throw new RuntimeException(
                    "iOSBundleId is REQUIRED when mobileOS=ios"
            );
        }

        XCUITestOptions opts = new XCUITestOptions();
        opts.setPlatformName("iOS");
        opts.setAutomationName("XCUITest");
        opts.setDeviceName(ConfigReader.get("deviceName"));
        opts.setUdid(ConfigReader.get("udid"));
        opts.setBundleId(bundleId);
        opts.setNoReset(noReset);
        opts.setNewCommandTimeout(
                Duration.ofSeconds(ConfigReader.getInt("newCommandTimeout", 600))
        );

        return opts;
    }

}

