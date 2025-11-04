package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

public class TC_010 extends setup {

    public static void main(String[] args) {
        TC_010 test = new TC_010();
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
            searchInput.sendKeys("asdfoiuqwe12345");
            searchInput.submit();

            // Wait for message to load
            Thread.sleep(3000);

            // Step 4: Identify "No results found" message
            WebElement resultMessage = driver.findElement(By.xpath("//*[contains(text(),'No results found')]"));

            if (resultMessage.isDisplayed()) {
                System.out.println("Test Passed: 'No results found' message displayed correctly.");
            } else {
                System.out.println("Test Failed: Message not displayed.");
                captureScreenshot("TC_010_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_010_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }

    }
}
