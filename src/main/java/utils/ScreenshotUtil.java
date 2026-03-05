package utils;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.openqa.selenium.io.FileHandler;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot; 

import com.qa.BaseClass.BaseClass;

public class ScreenshotUtil extends BaseClass
{ 
public static String captureScreenshot(String testName) 
{

    // Take Screenshot
    TakesScreenshot ts = (TakesScreenshot) driver;
    File src = ts.getScreenshotAs(OutputType.FILE);

    // Create timestamp
    String timeStamp = LocalDateTime.now()
            .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

    // Create Path
    String path = System.getProperty("user.dir")
            + "/screenshots/"
            + testName + "_" + timeStamp + ".png";

    try {
        File dest = new File(path);
        FileHandler.copy(src, dest); 
    } catch (Exception e) {
        e.printStackTrace();
    }

    // return screenshot location
    return path;
}
}