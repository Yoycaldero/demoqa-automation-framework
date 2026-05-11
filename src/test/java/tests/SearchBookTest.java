package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.BookStorePage;

public class SearchBookTest extends BaseTest {

    @Test
    public void searchExistingBook() throws InterruptedException {

        // Ir directamente a Book Store
        driver.get("https://demoqa.com/books");

        BookStorePage bookStorePage = new BookStorePage(driver);

        System.out.println("Buscando libro existente...");

        bookStorePage.searchBook("Git Pocket Guide");

        Thread.sleep(3000);

        Assert.assertTrue(
                bookStorePage.getPageSource().contains("Git Pocket Guide")
        );

        System.out.println("BOOK SEARCH TEST PASSED");
    }
}