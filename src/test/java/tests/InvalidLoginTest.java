package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class InvalidLoginTest extends BaseTest {

    @Test
    public void invalidLogin() throws InterruptedException {

        System.out.println("Creando LoginPage...");
        LoginPage loginPage = new LoginPage(driver);

        System.out.println("Click en login principal...");
        loginPage.clickLoginButton();

        System.out.println("Intentando login inválido...");
        loginPage.login("wrongUser", "wrongPassword");

        Thread.sleep(3000);

        String currentUrl = driver.getCurrentUrl();

        System.out.println("URL actual: " + currentUrl);

        // Validar que siga en login
        Assert.assertTrue(currentUrl.contains("login"));

        System.out.println("INVALID LOGIN TEST PASSED");
    }
}