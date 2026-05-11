package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProfilePage;

public class LoginTest extends BaseTest {

    @Test
    public void successfulLogin() throws InterruptedException {

        System.out.println("Creando LoginPage...");
        LoginPage loginPage = new LoginPage(driver);

        System.out.println("Click en login principal...");
        loginPage.clickLoginButton();

        System.out.println("Haciendo login...");
        loginPage.login("testuser", "Test123!");

        // Esperar 4 segundos
        Thread.sleep(4000);

        ProfilePage profilePage = new ProfilePage(driver);

        String currentUrl = driver.getCurrentUrl();

        System.out.println("URL actual: " + currentUrl);

        // Validar URL
        Assert.assertTrue(currentUrl.contains("profile"));

        // Validar usuario logueado
        System.out.println("Usuario logueado: " + profilePage.getLoggedUser());

        Assert.assertEquals(profilePage.getLoggedUser(), "testuser");

        // Validar botón logout
        Assert.assertTrue(profilePage.isLogoutButtonDisplayed());

        System.out.println("TEST PASSED");
    }
}