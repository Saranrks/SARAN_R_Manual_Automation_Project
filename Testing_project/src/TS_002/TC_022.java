package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

public class TC_022 extends setup {

    public static void main(String[] args) {
        TC_022 test = new TC_022();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup Browser
            setUpBrowser();

            // Step 2: Navigate to product listing page
            driver.get("https://www.oyster.com/destinations/key-west/");
            Thread.sleep(2000);

            // Step 3: Apply 3 different filters
            driver.findElement(By.xpath("//*[contains(text(),'Medium')]")).click();
            Thread.sleep(1000);

            driver.findElement(By.xpath("//*[contains(text(),'Red')]")).click();
            Thread.sleep(1000);

            driver.findElement(By.xpath("//*[contains(text(),'Brand A')]")).click();
            Thread.sleep(3000);

            // Step 4: Locate badge
            WebElement badge = driver.findElement(By.cssSelector(".filter-badge"));
            String badgeCount = badge.getText().trim();

            // Step 5: Validate count
            if (badgeCount.equals("3")) {
                System.out.println("Test Passed: Filter badge correctly displays 3.");
            } else {
                System.out.println("Test Failed: Badge missing or incorrect count. Value: " + badgeCount);
                captureScreenshot("TC_022_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_022_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }
    }
}
