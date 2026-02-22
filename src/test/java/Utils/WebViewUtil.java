package Utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.remote.SupportsContextSwitching;

import java.util.Set;

public class WebViewUtil {


    private final SupportsContextSwitching driver;

        public WebViewUtil(AppiumDriver driver) {
            this.driver = (SupportsContextSwitching) driver;
        }

        public void switchToWebView() {
            Set<String> contexts = driver.getContextHandles();
            System.out.println("Available contexts: " + contexts);
            for (String context : driver.getContextHandles()) {
                if (context.toLowerCase().contains("webview")) {
                    driver.context(context);
                    return;
                }
            }
            throw new RuntimeException(" WebView not found");
        }

        public void switchToNative() {
            driver.context("NATIVE_APP");
        }
    }

