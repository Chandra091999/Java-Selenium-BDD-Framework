package utils;
import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;

public class ConfigReader {
    private static final Properties config = new Properties();
    static {
        try (InputStream input = ConfigReader.class.getResourceAsStream("/config.properties")) {
            if (input == null) throw new IllegalStateException("config.properties missing");
            config.load(input);
        } catch (IOException e) { throw new IllegalStateException(e); }
    }
    public static String get(String key) {
        return System.getProperty(key, config.getProperty(key));
    }
}
