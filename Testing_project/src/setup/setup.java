package setup;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class setup {

    public WebDriver driver;

    public void setUpBrowser() {
    	System.setProperty("webdriver.chrome.driver","C:\\Users\\saran\\eclipse-workspace\\Selenium practices\\driver\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    // Screenshot method on failure
    public void captureScreenshot(String name) {
        try {
            String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileHandler.copy(src, new File("./Screenshots/" + name + "_" + timestamp + ".png"));
            System.out.println("Screenshot Captured");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void browserClose() {
        if (driver != null) {
            driver.quit();
        }
    }
}
