package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setup() {

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        // Desactivar popup de contraseñas filtradas
        options.addArguments("--disable-save-password-bubble");

        // Desactivar notificaciones
        options.addArguments("--disable-notifications");

        // Desactivar administrador de contraseñas
        options.addArguments("--password-store=basic");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        driver.get("https://demoqa.com/books");
    }

    @AfterMethod
    public void tearDown() {

        if(driver != null){
            driver.quit();
        }
    }
}