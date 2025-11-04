package TS_001;

import org.openqa.selenium.By;

import setup.setup;

public class TC_001 extends setup {

    public static void main(String[] args) {

        TC_001 test = new TC_001();
        test.runTest();

    }

    public void runTest() {

        try {
            // Step 1: Setup browser
            setUpBrowser();

            // Step 2: Navigate to URL
            driver.get("https://www.oyster.com/destinations/key-west/");

            // Step 3: Verify element visibility
            boolean isVisible = driver.findElement(By.linkText("Get A Free Consultation Now!")).isDisplayed();

            if (isVisible) {
                System.out.println("Test Passed: Link is visible.");
            } else {
                System.out.println("Test Failed: Link is NOT visible.");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_001_Failed");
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
