package hooks;


import DriverFactory.DriverManager;
import DriverFactory.UnifiedDriverFactory;
import Utils.ConfigReader;
import Utils.ServerManager;
import io.cucumber.java.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.time.LocalTime;

public class Hooks {

//    public Hooks() {
//    }
//
//    @Before
//    public void beforeScenario() throws Exception {
//        if ("mobile".equalsIgnoreCase(ConfigReader.get("platform"))) {
//            ServerManager.startServerIfNeeded();      // MUST COME FIRST
//        }
//        RemoteWebDriver driver = UnifiedDriverFactory.createDriver();
//        DriverManager.setDriver(driver);
//
//        // Optional initial navigation for web:
//        if (!"mobile".equalsIgnoreCase(ConfigReader.get("platform"))) {
//            String base = ConfigReader.get("url");
//            if (base != null && !base.isBlank()) DriverManager.getWebDriver().get(base);
//        }
//    }
//
//    @After
//    public void afterScenario(Scenario scenario) {
//        try {
//            if (scenario.isFailed()) {
//                RemoteWebDriver drv = DriverManager.getDriver();
//                if (drv != null) {
//                    byte[] bytes = ((TakesScreenshot) drv).getScreenshotAs(OutputType.BYTES);
//                    scenario.attach(bytes, "image/png", "failure-screenshot");
//                }
//            }
//        } catch (Exception ignored) { }
//        finally {
//            DriverManager.quitDriver();
//            if ("mobile".equalsIgnoreCase(ConfigReader.get("platform"))) {
//                ServerManager.stopServer();
//            }
//        }
//    }







        /* =========================================================
           START APPIUM SERVER – ONCE BEFORE ALL SCENARIOS
           ========================================================= */
        @BeforeAll
        public static void beforeAll() {
            if ("mobile".equalsIgnoreCase(ConfigReader.get("platform"))) {
                ServerManager.startServerIfNeeded();
            }
        }

        /* =========================================================
           CREATE DRIVER – BEFORE EACH SCENARIO
           ========================================================= */
        @Before
        public void beforeScenario(Scenario scenario) throws Exception {
            System.out.println("SCENARIO START: " + scenario.getName());
            System.out.println("START TIME: " + LocalTime.now());
            boolean noReset = scenario.getSourceTagNames().contains("@noReset");
            System.out.println("DRIVER INIT START: " + LocalTime.now());
            RemoteWebDriver driver =
                    UnifiedDriverFactory.createDriver(noReset);

            DriverManager.setDriver(driver);
            System.out.println("DRIVER INIT END: " + LocalTime.now());
            // Web-only navigation safeguard
            if (!"mobile".equalsIgnoreCase(ConfigReader.get("platform"))) {
                String baseUrl = ConfigReader.get("url");
                if (baseUrl != null && !baseUrl.isBlank()) {
                    DriverManager.getWebDriver().get(baseUrl);
                }
            }
        }

        /* =========================================================
           QUIT DRIVER – AFTER EACH SCENARIO (ALWAYS)
           ========================================================= */
        @After
        public void afterScenario(Scenario scenario) {

            try {
                if (scenario.isFailed() && DriverManager.getDriver() != null) {
                    byte[] screenshot =
                            ((TakesScreenshot) DriverManager.getDriver())
                                    .getScreenshotAs(OutputType.BYTES);
                    scenario.attach(
                            screenshot,
                            "image/png",
                            "Failure Screenshot"
                    );
                }
            } catch (Exception e) {
                // intentionally ignored
            } finally {
                System.out.println("SCENARIO END: " + scenario.getName());
                System.out.println("END TIME: " + LocalTime.now());
                DriverManager.quitDriver(); // ALWAYS terminate session
            }
        }

        /* =========================================================
           STOP APPIUM SERVER – ONCE AFTER ALL SCENARIOS
           ========================================================= */
        @AfterAll
        public static void afterAll() {
            if ("mobile".equalsIgnoreCase(ConfigReader.get("platform"))) {
                ServerManager.stopServer();
            }
        }
    }



