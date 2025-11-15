package com.hybrid.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.hybrid.exception.TestExecutionException;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import static com.hybrid.constant.DateFormatConstant.FILE_TIMESTAMP;
import static com.hybrid.constant.FrameworkFileConstants.FS;
import static com.hybrid.constant.FrameworkFileConstants.PATH_FOLDER_REPORT;

public class ExtentManager {

    private static ExtentReports extent;
    private static final String REPORT_TIMESTAMP = new SimpleDateFormat(FILE_TIMESTAMP).format(new Date());
    private static final String REPORT_FOLDER_PATH = PATH_FOLDER_REPORT + FS + REPORT_TIMESTAMP;
    public static final String REPORT_IMAGE_FOLDER_PATH = REPORT_FOLDER_PATH + FS + "images";

    private ExtentManager() {
    }

    public static synchronized void init() {

        if (!new File(REPORT_FOLDER_PATH).exists()) {
            new File(REPORT_FOLDER_PATH).mkdirs();
        }

        if (!new File(REPORT_IMAGE_FOLDER_PATH).exists()) {
            new File(REPORT_IMAGE_FOLDER_PATH).mkdir();
        }

        String reportPath = REPORT_FOLDER_PATH + FS + "report.html";


        if (extent == null) {

            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setDocumentTitle("Automation Test Report");
            sparkReporter.config().setReportName("Parallel Execution Report");
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setTimelineEnabled(true);

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);

            // System info
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("User", System.getProperty("user.name"));
        }
    }


    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            throw new TestExecutionException("ExtentReports not initialized! Call ExtentManager.init() first.");
        }
        return extent;
    }

    public static synchronized void flush() {
        if (extent != null) {
            extent.flush();
        }
    }
}
