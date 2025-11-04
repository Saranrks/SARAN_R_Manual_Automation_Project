package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

import java.util.List;

public class TC_052 extends setup {

    public static void main(String[] args) {
        TC_052 test = new TC_052();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Launch browser
            setUpBrowser();

            // Step 2: Navigate to product/destination page
            driver.get("https://www.oyster.com/destinations/key-west/");
            Thread.sleep(2000);

            // Step 3: Locate stock/availability labels
            List<WebElement> stockList = driver.findElements(By.cssSelector(".stock-status"));

            // Step 4: Validate presence and text
            boolean statusVisible = true;

            for (WebElement status : stockList) {
                String value = status.getText().trim().toLowerCase();
                if (!(value.contains("in stock") || value.contains("out of stock"))) {
                    statusVisible = false;
                    break;
                }
            }

            if (stockList.size() > 0 && statusVisible) {
                System.out.println("Test Passed: Availability status displayed correctly.");
            } else {
                System.out.println("Test Failed: Availability status missing or incorrect.");
                captureScreenshot("TC_052_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_052_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }
    }
}
