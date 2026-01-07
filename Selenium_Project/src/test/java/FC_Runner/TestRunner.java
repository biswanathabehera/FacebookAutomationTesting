package FC_Runner;



import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/FacebookLogin.feature",
        glue = {"FC_stepdefination", "FC_hook"},
        plugin = {"pretty","html:target/cucumber-report.html"} ,
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
}


