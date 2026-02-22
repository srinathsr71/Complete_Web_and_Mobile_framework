package Utils;


import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;
import java.util.Objects;

import java.io.File;
import java.time.Duration;

//public final class ServerManager {
//
//    private static final ThreadLocal<AppiumDriverLocalService> SERVER = new ThreadLocal<>();
//
//    private ServerManager() {}
//
//    public static void startServerIfNeeded() {
//        boolean startAppium = ConfigReader.getBool("startAppium", false);
//        String platform = ConfigReader.get("platform");
//
//        // Start server only if mobile & startAppium=true
//        if (!"mobile".equalsIgnoreCase(platform) || !startAppium) {
//            return;
//        }
//
//        AppiumServiceBuilder builder = new AppiumServiceBuilder()
//                .withArgument(GeneralServerFlag.SESSION_OVERRIDE)
//                .withArgument(GeneralServerFlag.LOG_LEVEL, "error")
////                .usingPort(7001);
//                .usingPort(29223)                         // your chosen server port
//                .withArgument(() -> "--adb-port", "5040") // critical fix
//                .withTimeout(Duration.ofSeconds(60));
//
//        // Create log folder based on device name
//        String deviceName = ConfigReader.get("deviceName");
//        File logDir = new File("appium-logs");
//        if (!logDir.exists()) {
//            boolean mkdirs = logDir.mkdirs();
//        }
//        builder.withLogFile(new File(logDir, deviceName + "-server.log"));
//
//        AppiumDriverLocalService service = AppiumDriverLocalService.buildService(builder);
//        service.start();
//
//        if (!service.isRunning()) {
//            throw new RuntimeException(" Appium server failed to start!");
//        }
//
//        SERVER.set(service);
//        System.out.println("✔ Appium server started at: " + service.getUrl());
//    }
//
//    public static String getServerUrl() {
//        AppiumDriverLocalService service = SERVER.get();
//        return service != null ? service.getUrl().toString() : null;
//    }
//
//    public static void stopServer() {
//        AppiumDriverLocalService service = SERVER.get();
//        if (service != null) {
//            service.stop();
//            SERVER.remove();
//            System.out.println("✔ Appium server stopped.");
//        }
//    }
//}

//public final class ServerManager {
//
//    private static final ThreadLocal<AppiumDriverLocalService> SERVER = new ThreadLocal<>();
//
//    private ServerManager() {}
//
//    public static void startServerIfNeeded() {
//
//        if (!ConfigReader.getBool("startAppium", false)) return;
//        if (!"mobile".equalsIgnoreCase(ConfigReader.get("platform"))) return;
//
//        AppiumServiceBuilder builder = new AppiumServiceBuilder()
//                .usingPort(ConfigReader.getInt("appiumPort", 4723))  // stable port
//                .withArgument(GeneralServerFlag.SESSION_OVERRIDE)
//                .withArgument(GeneralServerFlag.LOG_LEVEL, "warn")
//                .withTimeout(Duration.ofSeconds(90));
//
//        File logDir = new File("appium-logs");
//        if (!logDir.exists()) logDir.mkdirs();
//        builder.withLogFile(new File(logDir, "mobile-server.log"));
//
//        AppiumDriverLocalService service = AppiumDriverLocalService.buildService(builder);
//        service.start();
//
//        if (!service.isRunning())
//            throw new RuntimeException("Appium failed to start!");
//
//        SERVER.set(service);
//        System.out.println("Appium Running at => " + service.getUrl());
//    }
//
//    public static String getServerUrl() {
//        return SERVER.get().getUrl().toString();
//    }
//
//    public static void stopServer() {
//        if (SERVER.get() != null) {
//            SERVER.get().stop();
//            SERVER.remove();
//        }
//    }
//}



//public class ServerManager {

//    private static final ThreadLocal<AppiumDriverLocalService> service = new ThreadLocal<>();
//
//    public static void startServerIfNeeded() {
//
//        if (!"mobile".equalsIgnoreCase(ConfigReader.get("platform"))) return;
//        if (!ConfigReader.getBool("startAppium", true)) return; // enable/disable from config
//
//        // If already started, skip
//        if (Objects.nonNull(service.get()) && service.get().isRunning())
//            return;
//
//        AppiumServiceBuilder builder = new AppiumServiceBuilder()
//                .withArgument(GeneralServerFlag.SESSION_OVERRIDE)
//                .withTimeout(java.time.Duration.ofSeconds(120))
//                .withLogFile(new File("appium-logs/device-session.log"));
//
//        builder.usingPort(4723);              // FIXA: no random port now
//        builder.withArgument(() -> "--base-path", "/wd/hub");
//        builder.withArgument(() -> "--relaxed-security");
//        builder.withArgument(() -> "--local-timezone");
//
//        AppiumDriverLocalService local = AppiumDriverLocalService.buildService(builder);
//        local.start();
//
//        if (!local.isRunning())
//            throw new RuntimeException("APPIUM FAILED TO START");
//
//        service.set(local);
//        System.out.println("APPIUM STARTED => " + getServerUrl());
//    }
//
//    public static String getServerUrl() {
//        return service.get().getUrl().toString().replace("0.0.0.0","127.0.0.1");
//    }
//
//    public static void stopServer() {
//        if (Objects.nonNull(service.get()) && service.get().isRunning()) {
//            service.get().stop();
//            service.remove();
//            System.out.println("APPIUM STOPPED.");
//        }
//    }
//private static final ThreadLocal<AppiumDriverLocalService> SERVER = new ThreadLocal<>();
//
//    private ServerManager() {}
//
//    public static void startServerIfNeeded() {
//        boolean startAppium = ConfigReader.getBool("startAppium", false);
//        String platform = ConfigReader.get("platform");
//
//        // Start server only if mobile & startAppium=true
//        if (!"mobile".equalsIgnoreCase(platform) || !startAppium) {
//            return;
//        }
//
//        AppiumServiceBuilder builder = new AppiumServiceBuilder()
//                .withArgument(GeneralServerFlag.SESSION_OVERRIDE)
//                .withArgument(GeneralServerFlag.LOG_LEVEL, "error")
//                .usingAnyFreePort();
//
//        // Create log folder based on device name
//        String deviceName = ConfigReader.get("deviceName");
//        File logDir = new File("appium-logs");
//        if (!logDir.exists()) {
//            boolean mkdirs = logDir.mkdirs();
//        }
//        builder.withLogFile(new File(logDir, deviceName + "-server.log"));
//
//        AppiumDriverLocalService service = AppiumDriverLocalService.buildService(builder);
//        service.start();
//
//        if (!service.isRunning()) {
//            throw new RuntimeException(" Appium server failed to start!");
//        }
//
//        SERVER.set(service);
//        System.out.println("✔ Appium server started at: " + service.getUrl());
//    }
//
//    public static String getServerUrl() {
//        AppiumDriverLocalService service = SERVER.get();
//        return service != null ? service.getUrl().toString() : null;
//    }
//
//    public static void stopServer() {
//        AppiumDriverLocalService service = SERVER.get();
//        if (service != null) {
//            service.stop();
//            SERVER.remove();
//            System.out.println("✔ Appium server stopped.");
//        }
//    }
//}


//}



public final class ServerManager {

    private static final ThreadLocal<AppiumDriverLocalService> SERVER = new ThreadLocal<>();

    private ServerManager() {}

    public static void startServerIfNeeded() {
        boolean startAppium = ConfigReader.getBool("startAppium", false);
        String platform = ConfigReader.get("platform");

        // Only start if platform=mobile and startAppium=true
        if (!"mobile".equalsIgnoreCase(platform) || !startAppium) {
            return;
        }

        // Build server on any free port
        AppiumServiceBuilder builder = new AppiumServiceBuilder()
                .usingAnyFreePort()
                .withArgument(GeneralServerFlag.SESSION_OVERRIDE)
                .withArgument(GeneralServerFlag.LOCAL_TIMEZONE)
                .withArgument(
                        GeneralServerFlag.ALLOW_INSECURE,
                        "uiautomator2:chromedriver_autodownload"
                )
                .withTimeout(Duration.ofSeconds(5));


        // Log file
        String deviceName = ConfigReader.get("deviceName");
        File logDir = new File("appium-logs");
        if (!logDir.exists()) {
            logDir.mkdirs();
        }
        builder.withLogFile(new File(logDir, deviceName + "-server.log"));

        // Start Appium
        AppiumDriverLocalService service = AppiumDriverLocalService.buildService(builder);
        service.start();

        if (!service.isRunning()) {
            throw new RuntimeException("Appium server failed to start!");
        }

        SERVER.set(service);

        System.out.println("Appium Running at => " + service.getUrl());
    }

    public static String getServerUrl() {
        //AppiumDriverLocalService service = SERVER.get();
        //return service != null ? service.getUrl().toString() : null;
        AppiumDriverLocalService service = SERVER.get();
        return service != null
                ? service.getUrl().toString().replace("0.0.0.0", "127.0.0.1")
                : null;
    }

    public static void stopServer() {
        AppiumDriverLocalService service = SERVER.get();
        if (service != null) {
            service.stop();
            SERVER.remove();
            System.out.println("Appium server stopped.");
        }
    }
}
