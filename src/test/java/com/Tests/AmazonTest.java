package com.Tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.Base.BaseTest;

public class AmazonTest extends BaseTest {
	@Test
    public void searchProduct() {

        driver.get("https://www.amazon.in");
     // Explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // ✅ Wait for page to fully load
        wait.until(d ->{ String state = ((JavascriptExecutor) d)
                .executeScript("return document.readyState").toString();
        return state.equals("complete");
        });

        // ✅ Debug (optional but helpful)
        System.out.println("Page Title: " + driver.getTitle());

        // ✅ Wait for search box
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox"))
        );

        // ✅ Perform search
        searchBox.sendKeys("Laptop");
        driver.findElement(By.id("nav-search-submit-button")).click();

        // ✅ Optional: Validate result page loaded
        wait.until(ExpectedConditions.titleContains("Laptop"));
        System.out.println("After Search Title: " + driver.getTitle());
    }

}
