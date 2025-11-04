package TS_001;

import org.openqa.selenium.By;

import setup.setup;

public class TC_003 extends setup {

    public static void main(String[] args) {
        TC_003 test = new TC_003();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup browser
            setUpBrowser();

            // Step 2: Navigate to URL
            driver.get("https://www.oyster.com/destinations/key-west/");

            // Step 3: Click on "Home" link
            driver.findElement(By.linkText("Home")).click();

            // Step 4: Verify navigation using URL check
            String currentURL = driver.getCurrentUrl();

            if (currentURL.equalsIgnoreCase("https://www.oyster.com/")) {
                System.out.println("Test Passed: Navigated to homepage successfully.");
            } else {
                System.out.println("Test Failed: Not redirected to homepage.");
                captureScreenshot("TC_003_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_003_Error");
        }

        finally {
            // Always close browser
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }
    }
}
