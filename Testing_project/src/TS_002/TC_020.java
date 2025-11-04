package TS_002;

import org.openqa.selenium.By;

import setup.setup;

public class TC_020 extends setup {

    public static void main(String[] args) {
        TC_020 test = new TC_020();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup browser
            setUpBrowser();

            // Step 2: Navigate to product listing page
            driver.get("https://www.oyster.com/destinations/key-west/");

            // Step 3: Click Buy Now button
            driver.findElement(By.xpath("//*[contains(text(),'Buy Now')]")).click();
            Thread.sleep(3000);

            // Step 4: Verify page redirection by URL pattern
            String currentURL = driver.getCurrentUrl();

            if (currentURL.contains("checkout") || currentURL.contains("purchase")) {
                System.out.println("Test Passed: Buy Now redirected to checkout page.");
            } else {
                System.out.println("Test Failed: Buy Now did not redirect to checkout page.");
                captureScreenshot("TC_020_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_020_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }

    }
}
