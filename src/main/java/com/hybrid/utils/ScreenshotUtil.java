package com.hybrid.utils;

import com.hybrid.constant.DateFormatConstant;
import com.hybrid.reports.ExtentManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

import static com.hybrid.constant.FrameworkFileConstants.FS;


public class ScreenshotUtil {
    public static String captureBase64(WebDriver driver, String name) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            String base64 = ts.getScreenshotAs(OutputType.BASE64);
            return "data:image/png;base64," + base64;
        } catch (Exception e) {
            return null;
        }
    }

    public static String captureToFile(WebDriver driver) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String timestamp = new SimpleDateFormat(DateFormatConstant.FILE_TIMESTAMP_LONG).format(new Date());
            String destPath = ExtentManager.REPORT_IMAGE_FOLDER_PATH + FS + timestamp + ".png";
            File dest = new File(destPath);
            dest.getParentFile().mkdirs();
            Files.copy(src.toPath(), dest.toPath());
            return destPath;
        } catch (IOException e) {
            return null;
        }
    }

}
