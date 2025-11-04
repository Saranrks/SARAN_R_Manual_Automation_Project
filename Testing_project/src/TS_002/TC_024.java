package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

import java.util.List;

public class TC_024 extends setup {

    public static void main(String[] args) {
        TC_024 test = new TC_024();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup Browser
            setUpBrowser();

            // Step 2: Navigate to products page
            driver.get("https://www.oyster.com/destinations/key-west/");
            Thread.sleep(2000);

            // Step 3: Apply a filter (example: Medium size)
            driver.findElement(By.xpath("//*[contains(text(),'Medium')]")).click();
            Thread.sleep(2000);

            // Step 4: Click into product page
            driver.findElement(By.cssSelector(".product-card")).click();
            Thread.sleep(2000);

            // Step 5: Navigate browser back
            driver.navigate().back();
            Thread.sleep(3000);

            // Step 6: Check if filter persists
            List<WebElement> activeFilters =
                    driver.findElements(By.cssSelector(".filter-active"));

            if (activeFilters.size() > 0) {
                System.out.println("Test Passed: Filter persisted after browser back.");
            } else {
                System.out.println("Test Failed: Filter did not persist.");
                captureScreenshot("TC_024_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_024_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }
    }
}
