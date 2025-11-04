package TS_001;

import org.openqa.selenium.By;

import setup.setup;

public class TC_006 extends setup {

    public static void main(String[] args) {
        TC_006 test = new TC_006();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup browser
            setUpBrowser();

            // Step 2: Navigate to URL
            driver.get("https://www.oyster.com/destinations/key-west/");

            // Step 3: Click on Login link
            driver.findElement(By.linkText("Log In")).click();
            Thread.sleep(2000);

            // Step 4: Validate page navigation by checking URL
            String currentURL = driver.getCurrentUrl();

            if (currentURL.contains("login")) {
                System.out.println("Test Passed: Successfully navigated to login page.");
            } else {
                System.out.println("Test Failed: Not navigated to login page.");
                captureScreenshot("TC_006_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_006_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }

    }
}
