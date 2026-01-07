package FC_Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Homepage {


    WebDriver driver;

    public Homepage(WebDriver driver) {
        this.driver = driver;
    }

   By profileIcon = By.xpath("//div[@aria-label='Your profile']");

    
    public boolean isProfileVisible() {
    	
        return driver.findElement(profileIcon).isDisplayed();
    }
}
