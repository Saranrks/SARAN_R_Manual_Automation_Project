package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

import java.util.List;

public class TC_023 extends setup {

    public static void main(String[] args) {
        TC_023 test = new TC_023();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup browser
            setUpBrowser();

            // Step 2: Navigate to product listing page
            driver.get("https://www.oyster.com/destinations/key-west/");

            // Step 3: Apply conflicting filters (example)
            driver.findElement(By.xpath("//*[contains(text(),'Medium')]")).click();
            Thread.sleep(1000);

            driver.findElement(By.xpath("//*[contains(text(),'Extra Large')]")).click();
            Thread.sleep(3000);

            // Step 4: Check for "No results found" message
            List<WebElement> noResultsMsg =
                    driver.findElements(By.xpath("//*[contains(text(),'No results found')]"));

            if (noResultsMsg.size() > 0) {
                System.out.println("Test Passed: 'No results found' message displayed.");
            } else {
                System.out.println("Test Failed: 'No results found' message is missing.");
                captureScreenshot("TC_023_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_023_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }
    }
}
