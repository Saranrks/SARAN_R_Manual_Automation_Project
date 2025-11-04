package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

import java.util.List;

public class TC_048 extends setup {

    public static void main(String[] args) {
        TC_048 test = new TC_048();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup Browser
            setUpBrowser();

            // Step 2: Navigate to destination/product page
            driver.get("https://www.oyster.com/destinations/key-west/");
            Thread.sleep(2000);

            // Step 3: Capture all product prices
            List<WebElement> prices = driver.findElements(By.cssSelector(".product-price"));

            boolean formatValid = true;

            // Step 4: Validate format of each price
            for (WebElement price : prices) {
                String value = price.getText().trim();

                // Checking e.g., "₹50/night"
                if (!value.matches("^₹\\d+\\/night$")) {
                    formatValid = false;
                    break;
                }
            }

            // Step 5: Validate visibility & formatting
            if (prices.size() > 0 && formatValid) {
                System.out.println("Test Passed: Prices are visible and correctly formatted.");
            } else {
                System.out.println("Test Failed: Incorrect or missing price formatting.");
                captureScreenshot("TC_048_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_048_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }
    }
}
