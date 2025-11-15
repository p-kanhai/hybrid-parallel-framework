package com.hybrid.utils;

import com.hybrid.exception.TestExecutionException;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import static com.hybrid.constant.FrameworkFileConstants.PATH_PROPERTIES_EXECUTION;
import static com.hybrid.constant.WebAppConstant.BROWSER_TYPE;

public class ExecutionConfigUtil {

    private static ExecutionConfigUtil instance;
    private static final Object lock = new Object();
    private Properties props;

    private ExecutionConfigUtil() {
        try {
            props = new Properties();
            FileInputStream fis = new FileInputStream(PATH_PROPERTIES_EXECUTION);
            props.load(fis);
        } catch (FileNotFoundException e) {
            throw new TestExecutionException(e);
        } catch (IOException e) {
            throw new TestExecutionException(e);
        }

    }

    public static ExecutionConfigUtil getInstance() {
        if (instance == null) {
            synchronized (lock) {
                if (instance == null)
                    instance = new ExecutionConfigUtil();
            }
        }
        return instance;
    }

    public String getProperty(String key) {

        try {
            return props.getProperty(key);
        } catch (Exception e) {
            return null;
        }
    }

    public boolean getBooleanProperty(String key) {

        try {
            return Boolean.parseBoolean(props.getProperty(key));
        } catch (Exception e) {
            return false;
        }
    }

    public int getIntegersProperty(String key) {

        try {
            return Integer.parseInt(props.getProperty(key));
        } catch (Exception e) {
            return -1;
        }
    }


}
