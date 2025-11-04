package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

public class TC_050 extends setup {

    public static void main(String[] args) {
        TC_050 test = new TC_050();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup Browser
            setUpBrowser();

            // Step 2: Navigate to products page
            driver.get("https://www.oyster.com/destinations/key-west/");
            Thread.sleep(2000);

            // Step 3: Read current cart count
            WebElement cartCountElement = driver.findElement(By.cssSelector(".cart-count"));
            int initialCartCount = Integer.parseInt(cartCountElement.getText().trim());

            // Step 4: Click Add to Cart button on first product
            driver.findElement(By.cssSelector(".add-to-cart")).click();
            Thread.sleep(2000);

            // Step 5: Check updated cart count
            int updatedCartCount = Integer.parseInt(cartCountElement.getText().trim());

            // Step 6: Validate
            if (updatedCartCount > initialCartCount) {
                System.out.println("Test Passed: Item successfully added to cart.");
            } else {
                System.out.println("Test Failed: Cart count did not update.");
                captureScreenshot("TC_050_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_050_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }
    }
}
