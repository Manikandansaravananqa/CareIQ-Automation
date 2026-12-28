package Testcases;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class Baseclass {

    protected WebDriver driver;

    @BeforeClass
    public void Browserlaunch() {

        driver = new ChromeDriver();

        driver.manage().deleteAllCookies();

        // Use explicit waits in Basepage
        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(0));

        driver.manage().window().maximize();

        driver.get(
            "https://d184w9ylaciaen.cloudfront.net/auth/login"
        );
    }

    public void captureScreenshot(String testName) {

        try {

            TakesScreenshot ts = (TakesScreenshot) driver;

            File source = ts.getScreenshotAs(OutputType.FILE);

            String timestamp = new SimpleDateFormat(
                "yyyyMMdd_HHmmss"
            ).format(new Date());

            String folder = System.getProperty("user.dir")
                    + "/screenshots/";

            Files.createDirectories(Paths.get(folder));

            String destination = folder + testName
                    + "_" + timestamp + ".png";

            Files.copy(
                source.toPath(),
                Paths.get(destination)
            );

            System.out.println(
                "Screenshot saved: " + destination
            );

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

   // @AfterClass
  //  public void teardown() {

    //    if (driver != null) {
     //       driver.quit();
      //  }
  //  }
}


