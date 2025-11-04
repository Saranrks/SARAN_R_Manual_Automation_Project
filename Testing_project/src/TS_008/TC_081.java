package TS_008;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

public class TC_081 extends setup {

    public static void main(String[] args) {
        TC_081 test = new TC_081();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup Browser
            setUpBrowser();

            // Step 2: Navigate to login page
            driver.get("https://www.oyster.com/destinations/key-west/");
            Thread.sleep(2000);

            // Step 3: Click login link (modify selector if needed)
            driver.findElement(By.linkText("Login")).click();
            Thread.sleep(2000);

            // Step 4: Enter valid username
            WebElement uname = driver.findElement(By.id("username"));
            uname.sendKeys("validUser");

            // Step 5: Enter valid password
            WebElement pass = driver.findElement(By.id("password"));
            pass.sendKeys("validPassword");

            // Step 6: Click Login button
            driver.findElement(By.id("loginBtn")).click();
            Thread.sleep(2000);

            // Step 7: Verify login success (check UI element after login)
            WebElement profile = driver.findElement(By.id("profileName"));

            if (profile.isDisplayed()) {
                System.out.println("Test Passed: Login successful with valid credentials.");
                captureScreenshot("TC_081_Passed");
            } else {
                System.out.println("Test Failed: Login unsuccessful.");
                captureScreenshot("TC_081_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_081_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }

    }
}
