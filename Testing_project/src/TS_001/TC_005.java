package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

import java.util.List;

public class TC_005 extends setup {

    public static void main(String[] args) {
        TC_005 test = new TC_005();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup browser
            setUpBrowser();

            // Step 2: Navigate to URL
            driver.get("https://www.oyster.com/destinations/key-west/");

            // Step 3: Locate search input
            WebElement searchInput = driver.findElement(By.id("search-input"));
            searchInput.sendKeys("hotel");

            // Wait a moment for suggestions to appear
            Thread.sleep(2000);

            // Step 4: Capture suggestions
            List<WebElement> suggestions = driver.findElements(By.cssSelector(".algolia-autocomplete .aa-suggestion"));

            if (suggestions.size() > 0) {
                System.out.println("Test Passed: Search accepted input and suggestions are displayed.");
            } else {
                System.out.println("Test Failed: Suggestions are not displayed.");
                captureScreenshot("TC_004_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_004_Error");
        }

        finally {
            // Always close browser
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }

    }
}
