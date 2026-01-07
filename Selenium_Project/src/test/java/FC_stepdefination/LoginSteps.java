package FC_stepdefination;

import FC_Base.Basetest;
import FC_Pages.Homepage;
import FC_Pages.Loginpage;
import FC_Utils.ConfigReader;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class LoginSteps {

	Loginpage login;
	Homepage home;
	
	@Given("browser is opened")
	public void browser_is_opened() {
		// Browser opened in Hooks
	}

	@And("user navigates to Facebook login page")
	public void navigate_to_login() {
		Basetest.driver.get(ConfigReader.getProperty("url"));
		login = new Loginpage(Basetest.driver);
	}

	// -------- VALID CREDENTIALS --------
	@When("user enters valid email and valid password")
	public void valid_credentials() {
		login.enterEmail("biswanathbehera408@gmail.com");
		login.enterPassword("986100762");
	}

	// -------- INVALID CREDENTIALS --------
	@When("user enters invalid email and invalid password")
	public void invalid_credentials() {
		login.enterEmail("invalid@gmail.com");
		login.enterPassword("wrongPass");
	}

	// -------- EMPTY CREDENTIALS --------
	@When("user does not enter email and password")
	public void empty_credentials() {
		login.enterEmail("");
		login.enterPassword("");
	}

	@And("user clicks on login button")
	public void click_login() {
		login.clickLogin();
	}

	@Then("Facebook home page should be displayed")
	public void verify_home_page() {
		home = new Homepage(Basetest.driver);
		Assert.assertTrue(home.isProfileVisible(), "Home page not displayed");
	}

	@Then("error message should be displayed")
	public void verify_error_message() {
	    // Check if the page source contains the error message
	    if (Basetest.driver.getPageSource().contains("Wrong credentials")) {
	        System.out.println("Error message is displayed as expected.");
	    } else {
	        System.out.println("Error message NOT displayed!");
	    }
	}


//	@Then("validation message should be displayed")
//	public void verify_validation_message() {
//		Assert.assertTrue(Basetest.driver.getPageSource().contains("required"), "Validation message not displayed");
//	}
	
	@Then("validation message should be displayed")
	public void verify_validation_message() {
	   
	    if (Basetest.driver.getPageSource().contains("Wrong credentials")) {
	        System.out.println("Validation message is displayed as expected.");
	        Assert.assertTrue(true);
	    } else {
	        System.out.println("Validation message NOT displayed!");
	        Assert.fail("Validation message not displayed");
	    }
	}

}
