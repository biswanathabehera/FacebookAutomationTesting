package FC_stepdefination;

import org.testng.Assert;

import FC_Base.Basetest;
import FC_Pages.Homepage;
import io.cucumber.java.en.Then;

public class Homestep {

	 Homepage home;

	    @Then("profile icon should be visible")
	    public void profile_icon_should_be_visible() {
	        home = new Homepage(Basetest.driver);
	        Assert.assertTrue(home.isProfileVisible(), "Profile icon is not visible");
	    }

	    @Then("logout option should be available")
	    public void logout_option_should_be_available() {
	        Assert.assertTrue(
	                Basetest.driver.getPageSource().contains("Log Out"),
	                "Logout option not available"
	        );
	    }
}
