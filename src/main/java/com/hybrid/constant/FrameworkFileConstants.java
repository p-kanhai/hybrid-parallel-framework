package com.hybrid.constant;

import java.io.File;

public class FrameworkFileConstants {

    // ======================
    // FOLDER & FILE NAMES
    // ======================
    public static final String FOLDER_TEST_DATA = "excel-test-data";

    public static final String NAME_WEB_TEST_DATA = "web_test_automation_practice";
    public static final String NAME_API_TEST_DATA = "api_test_automation_practice";
    public static final String FOLDER_PROPERTIES = "properties";
    public static final String FOLDER_YAML = "yamls";
    public static final String FOLDER_API = "api";
    public static final String FOLDER_WEB = "web";
    public static final String LS = System.lineSeparator();
    public static final String FS = System.getProperty("file.separator");

    // ======================
    // FOLDER & FILE PATHS
    // ======================
    public static final String PATH_PROJECT = System.getProperty("user.dir");

    public static final String PATH_FOLDER_REPORT = PATH_PROJECT + FS + "reports";
    public static final String PATH_FOLDER_CONFIG = "src" + FS + "main" + FS + "resources" + FS + "config";
    public static final String PATH_PROPERTIES_EXECUTION = PATH_FOLDER_CONFIG + FS + FOLDER_PROPERTIES + FS + "execution.properties";
    public static final String PATH_YAML_API_PETSTORE = PATH_FOLDER_CONFIG + FS + FOLDER_YAML + FS + FOLDER_API + FS + "petstore.yaml";
    public static final String PATH_YAML_WEB = FS + "config" + FS + FOLDER_YAML + FS + FOLDER_WEB + FS + "web.yaml";

    public static final String PATH_WEB_DATA_FILE = PATH_FOLDER_CONFIG + FS + FOLDER_TEST_DATA + FS + NAME_WEB_TEST_DATA + ".xlsx";
    public static final String PATH_API_DATA_FILE = PATH_FOLDER_CONFIG + FS + FOLDER_TEST_DATA + FS + NAME_API_TEST_DATA + ".xlsx";
}
