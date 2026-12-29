package base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;
import utils.ConfigReader;
public class DriverFactory {
    public static WebDriver createDriver() {
        // Selenium Manager automatically resolves browser drivers.
        return switch (ConfigReader.get("browser").toLowerCase(java.util.Locale.ROOT)) {
            case "chrome" -> new ChromeDriver();
            case "firefox" -> new FirefoxDriver();
            case "edge" -> new EdgeDriver();
            default -> throw new IllegalArgumentException("Unsupported browser");
        };
    }
}
