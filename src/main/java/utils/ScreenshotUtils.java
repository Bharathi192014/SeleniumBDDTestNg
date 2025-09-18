package utils;
import base.BaseTest;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils{


    private static final String REPORTS_PATH = "target/extent-reports/screenshots/";

    public static String takeScreenshot(WebDriver driver, String screenshotName) {
        try {
            // Add timestamp for unique name
            String timestamp = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
            String filename = screenshotName.replaceAll("[^a-zA-Z0-9]", "_") + "_" + timestamp + ".png";
            String path = "target/extent-reports/screenshots/" + filename;

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File(path);
            Files.createDirectories(dest.getParentFile().toPath()); // create folders if not exist
            Files.copy(src.toPath(), dest.toPath());

            return path;
        } catch (Exception e) {
            throw new RuntimeException("Failed to capture screenshot: " + e.getMessage(), e);
        }
    }
}


