
package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import utils.ConfigReader;

public class DriverFactory {

    public static WebDriver createDriver() {

        return switch (ConfigReader.get("browser")
                .toLowerCase(java.util.Locale.ROOT)) {

            case "chrome" -> new ChromeDriver();

            case "firefox" -> new FirefoxDriver();

            case "edge" -> {
                EdgeOptions options = new EdgeOptions();

                options.addArguments("--headless=new");
                options.addArguments("--window-size=1920,1080");

                yield new EdgeDriver(options);
            }

            default -> throw new IllegalArgumentException(
                    "Unsupported browser");
        };
    }
}
