package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;

import setup.setup;

public class TC_080 extends setup {

    public static void main(String[] args) {
        TC_080 test = new TC_080();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup browser
            setUpBrowser();

            // Step 2: Navigate to page
            driver.get("https://www.oyster.com/destinations/key-west/");
            Thread.sleep(2000);

            // Step 3: Resize to mobile screen
            driver.manage().window().setSize(new Dimension(375, 812));
            Thread.sleep(1500);

            // Step 4: Identify footer columns
            // (Adjust selector if your app differs)
            java.util.List<WebElement> columns = driver.findElements(By.cssSelector("footer .column"));

            boolean stackedCorrectly = true;

            for (WebElement col : columns) {
                int width = col.getSize().width;

                // Columns should be narrow enough to be stacked
                if (width > 200) {
                    stackedCorrectly = false;
                    break;
                }
            }

            if (stackedCorrectly) {
                System.out.println("Test Passed: Footer columns stack correctly on mobile.");
                captureScreenshot("TC_080_Passed");
            } else {
                System.out.println("Test Failed: Footer columns are not stacked correctly.");
                captureScreenshot("TC_080_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_080_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }
    }
}
