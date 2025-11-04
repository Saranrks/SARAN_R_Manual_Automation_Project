package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;

import setup.setup;

public class TC_004 extends setup {

    public static void main(String[] args) {
        TC_004 test = new TC_004();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup browser
            setUpBrowser();

            // Step 2: Navigate
            driver.get("https://www.oyster.com/destinations/key-west/");

            // Step 3: Check if hamburger icon visible BEFORE resizing
            boolean iconBeforeResize = driver.findElement(By.cssSelector(".nav-icon")).isDisplayed();

            if (iconBeforeResize) {
                System.out.println("Test Failed: Hamburger icon is visible before resizing.");
                captureScreenshot("TC_005_Failed_BeforeResize");
            } else {
                System.out.println("Hamburger icon hidden on full screen as expected.");
            }

            // Step 4: Resize to mobile view
            driver.manage().window().setSize(new Dimension(375, 812));
            Thread.sleep(2000);

            // Step 5: Check again AFTER resizing
            WebElement iconAfterResize = driver.findElement(By.cssSelector(".nav-icon"));

            if (iconAfterResize.isDisplayed()) {
                System.out.println("Test Passed: Hamburger icon appears after resizing.");
            } else {
                System.out.println("Test Failed: Hamburger icon did not appear after resizing.");
                captureScreenshot("TC_005_Failed_AfterResize");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_005_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }

    }
}
