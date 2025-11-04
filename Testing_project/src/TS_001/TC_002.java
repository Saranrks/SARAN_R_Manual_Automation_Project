package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

public class TC_002 extends setup{

    public static void main(String[] args) {
        TC_002 test = new TC_002();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup browser
            setUpBrowser();

            // Step 2: Navigate to URL
            driver.get("https://www.oyster.com/destinations/key-west/");

            // Step 3: Locate navbar
            WebElement navbar = driver.findElement(By.cssSelector("nav"));

            // Step 4: Verify visibility
            if (navbar.isDisplayed()) {
                System.out.println("Test Passed: Navbar is visible on page load.");
            } else {
                System.out.println("Test Failed: Navbar is NOT visible.");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_002_Failed");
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
