package FaceBook_DDT_testing;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
	WebDriver driver;
	By email = By.id("email");
	By pass = By.id("pass");
	By loginButton = By.name("login");

	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	public void login(String username, String passward) {
		driver.get("https://www.facebook.com/");
		driver.findElement(email).clear();
		driver.findElement(email).sendKeys(username);

		driver.findElement(pass).clear();
		driver.findElement(pass).sendKeys(passward);

		driver.findElement(loginButton).click();
	}
	public boolean isLoginSuccessful() {
	    try {
	        WebElement profile = driver.findElement(By.xpath("//a[contains(@href, 'profile')]"));
	        return profile.isDisplayed();
	        
	    } catch (NoSuchElementException e) {
	        return false;
	    }
	}

}
