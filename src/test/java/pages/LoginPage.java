package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Botón login de la página principal
    By loginButtonHome = By.id("login");

    // Campos del formulario login
    By usernameField = By.id("userName");

    By passwordField = By.id("password");

    // Botón login dentro del formulario
    By loginSubmitButton = By.id("login");

    By loggedUser = By.id("userName-value");

    public String getLoggedUser(){
        return driver.findElement(loggedUser).getText();
    }

    // Click al botón login de la página principal
    public void clickLoginButton() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(loginButtonHome));

        driver.findElement(loginButtonHome).click();
    }

    // Login
    public void login(String username, String password){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));

        driver.findElement(usernameField).sendKeys(username);

        driver.findElement(passwordField).sendKeys(password);

        driver.findElement(loginSubmitButton).click();
    }
}