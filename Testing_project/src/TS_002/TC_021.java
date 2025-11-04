package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

import java.util.List;

public class TC_021 extends setup {

    public static void main(String[] args) {
        TC_021 test = new TC_021();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup browser
            setUpBrowser();

            // Step 2: Navigate to product listing page
            driver.get("https://www.oyster.com/destinations/key-west/");

            // Step 3: Apply some filter first (example: Medium)
            driver.findElement(By.xpath("//*[contains(text(),'Medium')]")).click();
            Thread.sleep(2000);

            // Step 4: Click Reset All button
            driver.findElement(By.xpath("//*[contains(text(),'Reset All')]")).click();
            Thread.sleep(3000);

            // Step 5: Check if any active filters exist
            List<WebElement> activeFilters = driver.findElements(By.cssSelector(".filter-active"));

            if (activeFilters.size() == 0) {
                System.out.println("Test Passed: Filters cleared, product list reset successfully.");
            } else {
                System.out.println("Test Failed: Filters still active after Reset All.");
                captureScreenshot("TC_021_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_021_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }

    }
}
