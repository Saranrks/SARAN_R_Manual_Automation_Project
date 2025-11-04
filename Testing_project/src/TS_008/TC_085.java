package TS_008;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

public class TC_085 extends setup {

    public static void main(String[] args) {
        TC_085 test = new TC_085();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup Browser
            setUpBrowser();

            // Step 2: Navigate to login page
            driver.get("https://www.oyster.com/destinations/key-west/");
            Thread.sleep(2000);

            // Step 3: Click Login link
            driver.findElement(By.linkText("Login")).click();
            Thread.sleep(2000);

            // Step 4: Enter valid email but leave password blank
            WebElement email = driver.findElement(By.id("username"));
            email.sendKeys("validuser@email.com");

            // (Password intentionally left blank)

            // Step 5: Click Login button
            driver.findElement(By.id("loginBtn")).click();
            Thread.sleep(2000);

            // Step 6: Locate error message element
            WebElement errorMsg = driver.findElement(By.id("loginError"));

            if (errorMsg.isDisplayed()) {
                System.out.println("Test Passed: Error message displayed for blank password.");
                captureScreenshot("TC_085_Passed");
            } else {
                System.out.println("Test Failed: No error shown for blank password.");
                captureScreenshot("TC_085_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_085_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }

    }
}
