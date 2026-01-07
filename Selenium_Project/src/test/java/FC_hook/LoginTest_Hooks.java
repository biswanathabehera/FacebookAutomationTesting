
package FC_hook;

import java.time.Duration;

import FC_Base.Basetest;
import FC_Utils.BrowserUtils;
import io.cucumber.java.After;
import io.cucumber.java.Before;


public class LoginTest_Hooks {
	@Before
    public void setup() {

		Basetest.driver = BrowserUtils.launchBrowser();
        Basetest.driver.manage().window().maximize();
        Basetest.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }

    @After
    public void tearDown() {
        Basetest.driver.quit();
    }
}

