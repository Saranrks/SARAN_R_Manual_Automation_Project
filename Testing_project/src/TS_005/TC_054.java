package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

public class TC_054 extends setup {

    public static void main(String[] args) {
        TC_054 test = new TC_054();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup Browser
            setUpBrowser();

            // Step 2: Navigate to products/destinations page
            driver.get("https://www.oyster.com/destinations/key-west/");
            Thread.sleep(2000);

            // Step 3: Capture current page number (assume text "1")
            WebElement pageNumber = driver.findElement(By.cssSelector(".page-number"));
            String initialPage = pageNumber.getText().trim();

            // Step 4: Click the NEXT pagination button
            driver.findElement(By.cssSelector(".pagination-next")).click();
            Thread.sleep(3000);

            // Step 5: Capture updated page number
            WebElement updatedPageNumber = driver.findElement(By.cssSelector(".page-number"));
            String newPage = updatedPageNumber.getText().trim();

            // Step 6: Validate if advanced to page 2
            if (!initialPage.equals(newPage) && newPage.equals("2")) {
                System.out.println("Test Passed: Pagination advanced to page 2 successfully.");
            } else {
                System.out.println("Test Failed: Pagination did not advance correctly.");
                captureScreenshot("TC_054_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_054_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }
    }
}
