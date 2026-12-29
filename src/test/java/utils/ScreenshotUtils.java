package utils;
import org.openqa.selenium.*;
import java.nio.file.*;
import java.io.IOException;

public class ScreenshotUtils {
    public static void capture(WebDriver driver, String name) throws IOException {
        Path folder = Paths.get("target", "screenshots");
        Files.createDirectories(folder);
        byte[] image = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        Files.write(folder.resolve(name + "-" + System.currentTimeMillis() + ".png"), image);
    }
}
