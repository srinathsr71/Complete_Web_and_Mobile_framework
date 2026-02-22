package Utils;

import java.io.FileInputStream;
import java.util.Properties;
public class CredsReader {



        private static final Properties props = new Properties();

        static {
            try {
                String path = System.getProperty("credsFilePath", "src/test/resources/creds.properties");
                props.load(new FileInputStream(path));
            } catch (Exception e) {
                throw new RuntimeException("Error loading credentials file", e);
            }
        }

        public static String get(String key) {
            return props.getProperty(key);
        }
    }

