package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

public class TC_009 extends setup {

    public static void main(String[] args) {
        TC_009 test = new TC_009();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup browser
            setUpBrowser();

            // Step 2: Navigate to URL
            driver.get("https://www.oyster.com/destinations/key-west/");

            // Step 3: Locate the search input field
            WebElement searchInput = driver.findElement(By.id("search-input"));

            // Step 4: Check if search input is currently focused
            WebElement activeElement = driver.switchTo().activeElement();

            if (activeElement.equals(searchInput)) {
                System.out.println("Test Passed: Cursor automatically focused on search bar.");
            } else {
                System.out.println("Test Failed: Cursor is not focused automatically on search bar.");
                captureScreenshot("TC_009_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_009_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }

    }
}
