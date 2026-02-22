package Utils;
import java.io.InputStream;
import java.util.Properties;

/**
 * Central config reader. Priority:
 *  1) System property (-Dkey=value)
 *  2) Environment variable (key)
 *  3) properties file (chosen by -Denv)
 */
public class ConfigReader {

        private static final Properties props = new Properties();

        static {
            String env = System.getProperty("env", System.getenv().getOrDefault("ENV", "dev")).toLowerCase();
            String file = switch (env) {
                case "test" -> "testconfiguration.properties";
                case "prod" -> "prodconfig.properties";
                default -> "devconfiguration.properties";
            };
            try (InputStream is = ConfigReader.class.getClassLoader().getResourceAsStream(file)) {
                if (is != null) props.load(is);
                else System.err.println("Config file not found: " + file);
            } catch (Exception e) {
                throw new RuntimeException("Cannot load config file: " + file, e);
            }
        }

        private ConfigReader() {}

        public static String get(String key) {
            String s = System.getProperty(key);
            if (s != null) return s;
            s = System.getenv(key);
            if (s != null) return s;
            return props.getProperty(key);
        }

        public static boolean getBool(String key, boolean defaultVal) {
            String v = get(key);
            return v == null ? defaultVal : Boolean.parseBoolean(v);
        }

        public static int getInt(String key, int defaultVal) {
            String v = get(key);
            return v == null ? defaultVal : Integer.parseInt(v);
        }
    }

