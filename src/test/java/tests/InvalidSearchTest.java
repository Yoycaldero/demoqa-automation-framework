package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.BookStorePage;

public class InvalidSearchTest extends BaseTest {

    @Test
    public void searchNonExistingBook() throws InterruptedException {

        // Ir directamente a Book Store
        driver.get("https://demoqa.com/books");

        BookStorePage bookStorePage = new BookStorePage(driver);

        System.out.println("Buscando libro inexistente...");

        bookStorePage.searchBook("ABCDEFG123456");

        Thread.sleep(3000);

        Assert.assertFalse(
                bookStorePage.getPageSource().contains("ABCDEFG123456")
        );

        System.out.println("INVALID SEARCH TEST PASSED");
    }
}