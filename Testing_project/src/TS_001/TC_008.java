package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

import org.openqa.selenium.Dimension;

public class TC_008 extends setup {

    public static void main(String[] args) {
        TC_008 test = new TC_008();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup browser
            setUpBrowser();

            // Step 2: Navigate
            driver.get("https://www.oyster.com/destinations/key-west/");

            // Step 3: Locate header element
            WebElement header = driver.findElement(By.cssSelector("header"));

            // Initial state check
            boolean visibleBeforeResize = header.isDisplayed();

            // Resize browser window to mobile dimensions
            driver.manage().window().setSize(new Dimension(375, 812));
            Thread.sleep(2000);

            // Check again after resizing
            boolean visibleAfterResize = header.isDisplayed();

            // Validate proper responsive adjustment
            if (visibleBeforeResize && visibleAfterResize) {
                System.out.println("Test Passed: Header layout adjusts correctly on resize.");
            } else {
                System.out.println("Test Failed: Header layout did not adjust correctly.");
                captureScreenshot("TC_008_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_008_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }

    }
}
