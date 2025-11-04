package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TC_016 extends setup {

    public static void main(String[] args) {
        TC_016 test = new TC_016();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup browser
            setUpBrowser();

            // Step 2: Navigate to product list page
            driver.get("https://www.oyster.com/destinations/key-west/");

            // Step 3: Click Low to High price filter
            driver.findElement(By.xpath("//*[contains(text(),'Price (Low to High)')]")).click();
            Thread.sleep(3000);

            // Step 4: Fetch all product prices
            List<WebElement> priceElements = driver.findElements(By.cssSelector(".price"));

            // Extract numeric values
            List<Double> displayedPrices = new ArrayList<>();

            for (WebElement price : priceElements) {
                String value = price.getText().replace("$", "").trim();
                displayedPrices.add(Double.parseDouble(value));
            }

            // Create a copy and sort it
            List<Double> sortedPrices = new ArrayList<>(displayedPrices);
            Collections.sort(sortedPrices);

            // Step 5: Validate ascending order
            if (displayedPrices.equals(sortedPrices)) {
                System.out.println("Test Passed: Products are sorted Low to High.");
            } else {
                System.out.println("Test Failed: Products are not sorted correctly.");
                captureScreenshot("TC_016_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_016_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }

    }
}
