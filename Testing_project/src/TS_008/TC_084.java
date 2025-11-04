package TS_008;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

public class TC_084 extends setup {

    public static void main(String[] args) {
        TC_084 test = new TC_084();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup Browser
            setUpBrowser();

            // Step 2: Navigate to Login Page
            driver.get("https://www.oyster.com/destinations/key-west/");
            Thread.sleep(2000);

            // Step 3: Click Login Link
            driver.findElement(By.linkText("Login")).click();
            Thread.sleep(2000);

            // Step 4: Leave fields blank
            // (Do not enter text in username/password)

            // Step 5: Click Login Button
            driver.findElement(By.id("loginBtn")).click();
            Thread.sleep(2000);

            // Step 6: Locate error message
            WebElement errorMsg = driver.findElement(By.id("loginError"));

            if (errorMsg.isDisplayed()) {
                System.out.println("Test Passed: Error message displayed for blank login fields.");
                captureScreenshot("TC_084_Passed");
            } else {
                System.out.println("Test Failed: No error message shown for blank fields.");
                captureScreenshot("TC_084_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_084_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }

    }
}
