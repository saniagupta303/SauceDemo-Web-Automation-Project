package base;

import org.openqa.selenium.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class BaseTest {

	//Initialized WebDriver
    protected WebDriver driver;

    //Screenshot Capturing for each page on Success & Failure
    protected void takeScreenshot(String testName) {

        try {
        	
        	//Screenshot WebDriver
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            
            //Screenshot Path
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String folderPath = "src/test/resources/screenshots/";
            String filePath = folderPath + testName + "_" + timestamp + ".png";

            //Screenshot Saved
            Files.createDirectories(Paths.get(folderPath));
            Files.copy(srcFile.toPath(), Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);

            System.out.println("Screenshot Saved At : " + filePath);

        } 
        catch (IOException e) {
        	
            e.printStackTrace();
        }
    }
}