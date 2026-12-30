
package utils;

import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;
import java.util.Locale;

public class ConfigReader {

    private static final Properties config = new Properties();

    static {
        try (InputStream input = ConfigReader.class
                .getResourceAsStream("/config.properties")) {

            if (input == null) {
                throw new IllegalStateException("config.properties missing");
            }

            config.load(input);

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Failed to load config.properties", e);
        }
    }

    // Read configuration properties
    public static String get(String key) {

        if ("url".equals(key)) {
            return getEnvironmentUrl();
        }

        return System.getProperty(key, config.getProperty(key));
    }

    // Get selected environment
    public static String getEnvironment() {

        String environment = System.getProperty(
                "environment",
                config.getProperty("environment", "qa"))
                .trim()
                .toLowerCase(Locale.ROOT);

        switch (environment) {
            case "dev":
            case "qa":
            case "uat":
                return environment;

            default:
                throw new IllegalArgumentException(
                        "Unsupported environment: " + environment);
        }
    }

    // Get URL based on selected environment
    public static String getEnvironmentUrl() {

        String environment = getEnvironment();

        String url = System.getProperty(
                "url",
                config.getProperty(environment + ".url"));

        if (url == null || url.isBlank()) {
            throw new IllegalStateException(
                    "URL not configured for environment: " + environment);
        }

        System.out.println("Selected Environment: "
                + environment.toUpperCase(Locale.ROOT));

        System.out.println("Application URL: " + url);

        return url;
    }
}
