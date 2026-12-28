package Base;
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
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Basepage {
	 protected WebDriver driver;
	    protected WebDriverWait wait;

	    public Basepage(WebDriver driver) {

	        this.driver = driver;

	        wait = new WebDriverWait(
	            driver, Duration.ofSeconds(15)
	        );

	        PageFactory.initElements(driver, this);
	    }

	   
	    public void click(WebElement element) {

	        wait.until(
	            ExpectedConditions.elementToBeClickable(element)
	        ).click();
	    }


	   public void sendKeys(WebElement element, String value) {

	        WebElement field = wait.until(
	            ExpectedConditions.visibilityOf(element)
	        );

	        field.clear();
	        field.sendKeys(value);
	    }

	 
	    public String getText(WebElement element) {

	        return wait.until(
	            ExpectedConditions.visibilityOf(element)
	        ).getText();
	    }


	    public void waitForVisibility(WebElement element) {

	        wait.until(
	            ExpectedConditions.visibilityOf(element)
	        );
	    }

	 
	    public void waitForClick(WebElement element) {

	        wait.until(
	            ExpectedConditions.elementToBeClickable(element)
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

		        Files.copy(source.toPath(),
		                Paths.get(destination));

		        System.out.println("Screenshot saved: " + destination);

		    }
		    catch (IOException e) {
		        e.printStackTrace();
		    }
		}
	}


