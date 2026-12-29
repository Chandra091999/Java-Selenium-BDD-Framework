package hooks;
import base.DriverFactory;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.*;

public class Hooks {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    public static WebDriver getDriver() { return DRIVER.get(); }
    @Before
    public void setUp() {
        DRIVER.set(DriverFactory.createDriver());
        getDriver().manage().window().maximize();
    }
    @After
    public void tearDown(Scenario scenario) {
        WebDriver driver = getDriver();
        if (driver == null) return;
        try {
            if (scenario.isFailed()) {
                scenario.attach(((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES), "image/png", "Failure screenshot");
            }
        } catch (WebDriverException e) {
            System.err.println("Screenshot failed: " + e.getMessage());
        } finally {
            try { driver.quit(); } finally { DRIVER.remove(); }
        }
    }
}
