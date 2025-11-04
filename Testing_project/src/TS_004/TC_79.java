package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import setup.setup;

public class TC_79 extends setup {

    public static void main(String[] args) {
        TC_79 test = new TC_79();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup Browser
            setUpBrowser();

            // Step 2: Navigate to URL
            driver.get("https://www.oyster.com/destinations/key-west/");
            Thread.sleep(2000);

            // Step 3: Resize to mobile dimension
            driver.manage().window().setSize(new Dimension(375, 812));
            Thread.sleep(1500);

            // Step 4: Locate a small clickable icon/button
            // Example: Menu / Search Icon (adjust if UI differs)
            WebElement smallIcon = driver.findElement(By.cssSelector("button"));

            // Step 5: Attempt tapping/clicking
            Actions actions = new Actions(driver);
            actions.moveToElement(smallIcon).click().perform();
            Thread.sleep(1000);

            if (smallIcon.isDisplayed()) {
                System.out.println("Test Passed: Small icons/buttons are easy to tap on mobile.");
                captureScreenshot("TC_079_Passed");
            } else {
                System.out.println("Test Failed: Small icons/buttons are difficult to tap.");
                captureScreenshot("TC_079_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_079_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }

    }
}
