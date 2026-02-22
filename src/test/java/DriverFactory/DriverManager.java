package DriverFactory;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

/**
 * Thread-safe holder for the current scenario driver.
 */
public class DriverManager {

        private static final ThreadLocal<RemoteWebDriver> DRIVER = new ThreadLocal<>();

        private DriverManager() {}

        public static void setDriver(RemoteWebDriver driver) {
            DRIVER.set(driver);
        }

        public static RemoteWebDriver getDriver() {
            return DRIVER.get();
        }

        public static WebDriver getWebDriver() {
            return (WebDriver) DRIVER.get();
        }

        public static AppiumDriver getMobileDriver() {
            return (AppiumDriver) DRIVER.get();
        }

        public static void quitDriver() {
            RemoteWebDriver d = DRIVER.get();
            if (d != null) {
                try {
                    d.quit();
                } catch (Exception ignored) { }
                finally {
                    DRIVER.remove();
                }
            }
        }
    }
