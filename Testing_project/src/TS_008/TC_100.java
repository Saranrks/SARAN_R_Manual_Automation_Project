package TS_008;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

public class TC_100 extends setup {

    public static void main(String[] args) {
        TC_100 test = new TC_100();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup Browser
            setUpBrowser();

            // Step 2: Navigate to Login Page
            driver.get("https://www.oyster.com/destinations/key-west/");
            Thread.sleep(2000);

            // Step 3: Click Login link
            driver.findElement(By.linkText("Login")).click();
            Thread.sleep(2000);

            // Step 4: Click Forgot Password
            WebElement forgotLink = driver.findElement(By.linkText("Forgot Password?"));
            forgotLink.click();
            Thread.sleep(2000);

            // Step 5: Verify navigation
            // Example: Checking URL change or reset header
            boolean resetVisible = driver.getCurrentUrl().contains("reset")
                    || driver.findElement(By.tagName("h1")).getText().contains("Reset");

            if (resetVisible) {
                System.out.println("Test Passed: Forgot Password navigates to reset page.");
                captureScreenshot("TC_100_Passed");
            } else {
                System.out.println("Test Failed: Forgot Password did not navigate correctly.");
                captureScreenshot("TC_100_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_100_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }

    }
}
