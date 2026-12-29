package pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import utils.ConfigReader;

public class InventoryPage {
    private final WebDriverWait wait;
    private final By title = By.cssSelector("[data-test='title']");
    public InventoryPage(WebDriver driver) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(Long.parseLong(ConfigReader.get("waitSeconds"))));
    }
    public String getTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(title)).getText();
    }
}
