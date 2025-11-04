package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.setup;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class TC_047 extends setup {

    public static void main(String[] args) {
        TC_047 test = new TC_047();
        test.runTest();
    }

    public void runTest() {

        try {
            // Step 1: Setup Browser
            setUpBrowser();

            // Step 2: Navigate to the products page
            driver.get("https://www.oyster.com/destinations/key-west/");
            Thread.sleep(2000);

            // Step 3: Get all product card images
            List<WebElement> images = driver.findElements(By.cssSelector(".product-card img"));

            int brokenImageCount = 0;
            int index = 1;

            // Step 4: Validate each image URL
            for (WebElement img : images) {

                String imageURL = img.getAttribute("src");

                try {
                    URL url = new URL(imageURL);
                    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                    connection.setRequestMethod("GET");
                    connection.connect();

                    int statusCode = connection.getResponseCode();

                    if (statusCode != 200) {
                        System.out.println("Broken Image Found on Card " + index + ": " + imageURL);
                        brokenImageCount++;
                    }

                } catch (Exception innerEx) {
                    System.out.println("Exception checking image: " + imageURL);
                    brokenImageCount++;
                }

                index++;
            }

            // Step 5: Validate result
            if (brokenImageCount == 0) {
                System.out.println("Test Passed: No broken product card images.");
            } else {
                System.out.println("Test Failed: Broken images found on product cards.");
                captureScreenshot("TC_047_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot("TC_047_Error");
        }

        finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }
    }
}
