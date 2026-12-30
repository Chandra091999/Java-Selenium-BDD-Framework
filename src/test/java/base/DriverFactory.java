
package base;

import java.nio.file.Files;
import java.io.IOException;
import java.util.Locale;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import utils.ConfigReader;

public class DriverFactory {

    public static WebDriver createDriver() {

        return switch (ConfigReader.get("browser")
                .toLowerCase(Locale.ROOT)) {

            case "chrome" -> new ChromeDriver();

            case "firefox" -> new FirefoxDriver();

            case "edge" -> {

                EdgeOptions options = new EdgeOptions();

                options.addArguments("--headless=new");
                options.addArguments("--window-size=1920,1080");

                try {
                    String profilePath = Files.createTempDirectory(
                            "selenium-edge-").toAbsolutePath().toString();

                    options.addArguments("--user-data-dir=" + profilePath);

                } catch (IOException e) {
                    throw new IllegalStateException(
                            "Unable to create Edge profile", e);
                }

                yield new EdgeDriver(options);
            }

            default -> throw new IllegalArgumentException(
                    "Unsupported browser");
        };
    }
}
