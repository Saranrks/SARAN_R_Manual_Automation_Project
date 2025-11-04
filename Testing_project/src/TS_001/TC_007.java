package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

public class TC_007 extends setup {

    public static void main(String[] args) {
        TC_007 test = new TC_007();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup browser
            setUpBrowser();

            // Step 2: Navigate to URL
            driver.get("https://www.oyster.com/destinations/key-west/");

            // Step 3: Locate search input and enter invalid text
            WebElement searchInput = driver.findElement(By.id("search-input"));
            searchInput.sendKeys("xyz123qwerty");

            // Press enter to search
            searchInput.submit();
            Thread.sleep(3000);

            // Step 4: Locate "No results found" message
            WebElement message = driver.findElement(By.xpath("//*[contains(text(),'No results found')]"));

            if (message.isDisplayed()) {
                System.out.println("Test Passed: 'No results found' message displayed correctly.");
            } else {
                System.out.println("Test Failed: Message not displayed.");
                captureScreenshot("TC_007_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_007_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }

    }
}
