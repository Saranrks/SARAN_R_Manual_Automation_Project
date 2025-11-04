package TS_008;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

public class TC_097 extends setup {

    public static void main(String[] args) {
        TC_097 test = new TC_097();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup latest Firefox browser
            setUpBrowser(); 
            
            // (Ensure this method exists in BaseClass)

            // Step 2: Navigate to URL
            driver.get("https://www.oyster.com/destinations/key-west/");
            Thread.sleep(2000);

            boolean status = true;

            // ---- Core Check 1: Page title exists ----
            if (driver.getTitle().length() == 0) status = false;

            // ---- Core Check 2: Navbar visible ----
            WebElement navbar = driver.findElement(By.cssSelector("nav"));
            if (!navbar.isDisplayed()) status = false;

            // ---- Core Check 3: Search box visible ----
            WebElement search = driver.findElement(By.cssSelector("input[type='search']"));
            if (!search.isDisplayed()) status = false;

            // ---- Core Check 4: Footer visible ----
            WebElement footer = driver.findElement(By.tagName("footer"));
            if (!footer.isDisplayed()) status = false;

            // ---- Core Check 5: View Deal button exists ----
            WebElement viewDeal = driver.findElement(By.xpath("//a[contains(text(),'Deal')]"));
            if (!viewDeal.isDisplayed()) status = false;

            // Result conclusion
            if (status) {
                System.out.println("Test Passed: All 5 core checks passed in latest Firefox browser.");
                captureScreenshot("TC_097_Passed");
            } else {
                System.out.println("Test Failed: One or more core checks failed.");
                captureScreenshot("TC_097_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_097_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }

    }
}
