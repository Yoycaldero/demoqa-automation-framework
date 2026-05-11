package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BookStorePage {

    WebDriver driver;

    public BookStorePage(WebDriver driver) {
        this.driver = driver;
    }

    // Locator del buscador
    By searchBox = By.id("searchBox");

    public void searchBook(String bookName) {

        // Esperar hasta que aparezca el buscador
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement searchInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchBox)
        );

        // Escribir nombre del libro
        searchInput.sendKeys(bookName);
    }

    // Obtener HTML completo
    public String getPageSource() {
        return driver.getPageSource();
    }
}