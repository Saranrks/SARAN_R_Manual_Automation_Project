package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

import java.util.List;

public class TC_046 extends setup {

    public static void main(String[] args) {
        TC_046 test = new TC_046();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Launch browser
            setUpBrowser();

            // Step 2: Navigate to destination/product page
            driver.get("https://www.oyster.com/destinations/key-west/");
            Thread.sleep(2000);

            // Step 3: Locate all product/destination cards
            List<WebElement> cards = driver.findElements(By.cssSelector(".product-card"));

            // Step 4: Validate count > 0
            if (cards.size() > 0) {
                System.out.println("Test Passed: All product cards loaded successfully. Count: " + cards.size());
            } else {
                System.out.println("Test Failed: No product cards were loaded.");
                captureScreenshot("TC_046_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_046_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }
    }
}
