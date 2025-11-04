package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import setup.setup;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TC_019 extends setup {

    public static void main(String[] args) {
        TC_019 test = new TC_019();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup Browser
            setUpBrowser();

            // Step 2: Navigate to products page
            driver.get("https://www.oyster.com/destinations/key-west/");
            Thread.sleep(2000);

            // Step 3: Select "Price: Low to High"
            Select sortDropdown = new Select(driver.findElement(By.id("sort-by")));
            sortDropdown.selectByVisibleText("Price: Low to High");
            Thread.sleep(2000);

            // Step 4: Capture all displayed product prices
            List<WebElement> priceElements = driver.findElements(By.cssSelector(".product-price"));

            List<Double> originalPrices = new ArrayList<>();
            for (WebElement price : priceElements) {
                originalPrices.add(Double.parseDouble(price.getText().replace("$", "").trim()));
            }

            // Step 5: Copy & sort list manually
            List<Double> sortedPrices = new ArrayList<>(originalPrices);
            Collections.sort(sortedPrices);

            // Step 6: Compare sorted list with UI list
            if (originalPrices.equals(sortedPrices)) {
                System.out.println("Test Passed: Prices sorted Low to High correctly.");
            } else {
                System.out.println("Test Failed: Price sorting order incorrect.");
                captureScreenshot("TC_019_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_019_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }
    }
}
