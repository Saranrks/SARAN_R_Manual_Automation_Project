package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

import java.util.List;

public class TC_017 extends setup {

    public static void main(String[] args) {
        TC_017 test = new TC_017();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup browser
            setUpBrowser();

            // Step 2: Navigate to product listing page
            driver.get("https://www.oyster.com/destinations/key-west/");

            // Step 3: Click Medium size filter
            driver.findElement(By.xpath("//*[contains(text(),'Medium')]")).click();
            Thread.sleep(3000);

            // Step 4: Get all size labels in updated product list
            List<WebElement> sizes = driver.findElements(By.cssSelector(".size-label"));

            boolean allMedium = true;

            for (WebElement s : sizes) {
                if (!s.getText().equalsIgnoreCase("Medium")) {
                    allMedium = false;
                    break;
                }
            }

            // Step 5: Validate results
            if (allMedium) {
                System.out.println("Test Passed: List updates correctly to show only Medium size items.");
            } else {
                System.out.println("Test Failed: List contains non-Medium items.");
                captureScreenshot("TC_017_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_017_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }

    }

}
