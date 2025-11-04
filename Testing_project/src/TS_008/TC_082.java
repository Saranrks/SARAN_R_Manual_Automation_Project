package TS_008;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

public class TC_082 extends setup {

    public static void main(String[] args) {
        TC_082 test = new TC_082();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup Browser
            setUpBrowser();

            // Step 2: Navigate to login page
            driver.get("https://www.oyster.com/destinations/key-west/");
            Thread.sleep(2000);

            // Step 3: Click on Login link
            driver.findElement(By.linkText("Login")).click();
            Thread.sleep(2000);

            // Step 4: Enter VALID email
            WebElement email = driver.findElement(By.id("username"));
            email.sendKeys("validuser@email.com");

            // Step 5: Enter INVALID password
            WebElement pass = driver.findElement(By.id("password"));
            pass.sendKeys("wrongPass123");

            // Step 6: Click Login button
            driver.findElement(By.id("loginBtn")).click();
            Thread.sleep(2000);

            // Step 7: Check for error message
            WebElement errorMsg = driver.findElement(By.id("loginError"));

            if (errorMsg.isDisplayed()) {
                System.out.println("Test Passed: Error message displayed for invalid password.");
                captureScreenshot("TC_082_Passed");
            } else {
                System.out.println("Test Failed: Error message NOT displayed.");
                captureScreenshot("TC_082_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_082_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }

    }
}
