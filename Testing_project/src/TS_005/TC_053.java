package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

import java.util.ArrayList;
import java.util.Set;

@SuppressWarnings("unused")
public class TC_053 extends setup {

    public static void main(String[] args) {
        TC_053 test = new TC_053();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup Browser
            setUpBrowser();

            // Step 2: Navigate to product/hotel page
            driver.get("https://www.oyster.com/destinations/key-west/");
            Thread.sleep(2000);

            // Step 3: Store current window/tab count
            Set<String> initialTabs = driver.getWindowHandles();
            int initialCount = initialTabs.size();

            // Step 4: Click the "View Deal" button on first listing
            WebElement viewDealBtn = driver.findElement(By.cssSelector(".view-deal-btn"));
            viewDealBtn.click();
            Thread.sleep(3000);

            // Step 5: Store new tab count
            Set<String> finalTabs = driver.getWindowHandles();
            int finalCount = finalTabs.size();

            // Step 6: Validate if a new tab opened
            if (finalCount > initialCount) {
                System.out.println("Test Passed: New tab opened for booking partner.");
            } else {
                System.out.println("Test Failed: No new tab opened when clicking View Deal.");
                captureScreenshot("TC_053_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_053_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }
    }
}
