package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;

import setup.setup;

@SuppressWarnings("unused")
public class TC_077 extends setup {

    public static void main(String[] args) {
        TC_077 test = new TC_077();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Set up browser
            setUpBrowser();

            // Step 2: Navigate to the page
            driver.get("https://www.oyster.com/destinations/key-west/");
            Thread.sleep(2000);

            // Step 3: Resize to phone screen
            driver.manage().window().setSize(new Dimension(375, 812));
            Thread.sleep(2000);

            // Step 4: Check for horizontal scrollbar using JS
            JavascriptExecutor js = (JavascriptExecutor) driver;

            Long scrollWidth = (Long) js.executeScript("return document.documentElement.scrollWidth;");
            Long clientWidth = (Long) js.executeScript("return document.documentElement.clientWidth;");

            // Step 5: Validate display
            if (scrollWidth > clientWidth) {
                System.out.println("Test Failed: Horizontal scrollbar detected on phone screen.");
                captureScreenshot("TC_077_Failed");
            } else {
                System.out.println("Test Passed: Page fits perfectly on phone screen.");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_077_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }
    }
}
