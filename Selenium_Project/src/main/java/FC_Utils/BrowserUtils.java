package FC_Utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserUtils {

    public static WebDriver launchBrowser() {
        WebDriverManager.chromedriver().setup();
        return new ChromeDriver();
    }

	
}
