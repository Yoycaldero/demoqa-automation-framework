package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProfilePage {

    WebDriver driver;

    public ProfilePage(WebDriver driver){
        this.driver = driver;
    }

    By loggedUser = By.id("userName-value");

    By logoutButton = By.id("submit");

    public String getLoggedUser(){
        return driver.findElement(loggedUser).getText();
    }

    public boolean isLogoutButtonDisplayed(){
        return driver.findElement(logoutButton).isDisplayed();
    }
}