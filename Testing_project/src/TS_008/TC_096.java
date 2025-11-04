package TS_008;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

public class TC_096 extends setup {

    public static void main(String[] args) {
        TC_096 test = new TC_096();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup latest Chrome browser
            setUpBrowser();

            // Step 2: Navigate to URL
            driver.get("https://www.oyster.com/destinations/key-west/");
            Thread.sleep(2000);

            boolean status = true;

            // ---- Core Check 1: Page Title Visible ----
            if (driver.getTitle().length() == 0) status = false;

            // ---- Core Check 2: Navbar Exists ----
            WebElement navbar = driver.findElement(By.cssSelector("nav"));
            if (!navbar.isDisplayed()) status = false;

            // ---- Core Check 3: Search Field Exists ----
            WebElement search = driver.findElement(By.cssSelector("input[type='search']"));
            if (!search.isDisplayed()) status = false;

            // ---- Core Check 4: Footer Visibility ----
            WebElement footer = driver.findElement(By.tagName("footer"));
            if (!footer.isDisplayed()) status = false;

            // ---- Core Check 5: View Deal Buttons Available ----
            WebElement viewDealBtn = driver.findElement(By.xpath("//a[contains(text(),'Deal')]"));
            if (!viewDealBtn.isDisplayed()) status = false;


            // Result Handling
            if (status) {
                System.out.println("Test Passed: All 5 core checks passed in latest Chrome.");
                captureScreenshot("TC_096_Passed");
            } else {
                System.out.println("Test Failed: One or more core checks failed.");
                captureScreenshot("TC_096_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_096_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }

    }
}
