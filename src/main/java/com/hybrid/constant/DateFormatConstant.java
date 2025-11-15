package com.hybrid.constant;

public class DateFormatConstant {

    // ======================
    //  DATE ONLY FORMATS
    // ======================
    public static final String DATE_DD_MM_YYYY_SLASH = "dd/MM/yyyy";
    public static final String DATE_MM_DD_YYYY = "MM/dd/yyyy";
    public static final String DATE_YYYY_MM_DD = "yyyy-MM-dd";
    public static final String DATE_DD_MM_YYYY_DASH = "dd-MM-yyyy";
    public static final String DATE_DD_MMM_YYYY = "dd-MMM-yyyy";
    public static final String DATE_DD_MMMM_YYYY = "dd-MMMM-yyyy"; // e.g., 09-November-2025
    public static final String DATE_D_M_YYYY = "d-M-yyyy"; // single-digit days/months allowed

    // ======================
    //  TIME ONLY FORMATS
    // ======================
    public static final String TIME_HH_MM_SS = "HH:mm:ss";
    public static final String TIME_HH_MM = "HH:mm";
    public static final String TIME_HH_MM_SS_A = "hh:mm:ss a"; // e.g., 03:25:30 PM
    public static final String TIME_HH_MM_A = "hh:mm a";

    // ======================
    // DATE + TIME FORMATS
    // ======================
    public static final String DATETIME_DD_MM_YYYY_HH_MM_SS = "dd/MM/yyyy HH:mm:ss";
    public static final String DATETIME_DD_MM_YYYY_HH_MM_SS_A = "dd/MM/yyyy hh:mm:ss a";
    public static final String DATETIME_YYYY_MM_DD_HH_MM_SS = "yyyy-MM-dd HH:mm:ss";
    public static final String DATETIME_YYYY_MM_DD_T_HH_MM_SS = "yyyy-MM-dd'T'HH:mm:ss"; // ISO format
    public static final String DATETIME_YYYY_MM_DD_T_HH_MM_SS_SSS = "yyyy-MM-dd'T'HH:mm:ss.SSS"; // precise to milliseconds
    public static final String DATETIME_YYYY_MM_DD_T_HH_MM_SS_SSSZ = "yyyy-MM-dd'T'HH:mm:ss.SSSZ"; // with timezone offset
    public static final String DATETIME_YYYY_MM_DD_T_HH_MM_SSXXX = "yyyy-MM-dd'T'HH:mm:ssXXX"; // ISO8601 compliant
    public static final String DATETIME_DD_MMM_YYYY_HH_MM_SS = "dd-MMM-yyyy HH:mm:ss";
    public static final String DATETIME_DD_MMM_YYYY_HH_MM_SS_A = "dd-MMM-yyyy hh:mm:ss a";

    // ======================
    // FILE-SAFE TIMESTAMP FORMATS
    // ======================
    public static final String FILE_TIMESTAMP = "yyyyMMdd_HHmmss";
    public static final String FILE_TIMESTAMP_LONG = "yyyyMMdd_HHmmssSSS";
    public static final String FILE_DATE_ONLY = "yyyyMMdd";

    // ======================
    // API / JSON / LOGGING STANDARDS
    // ======================
    public static final String ISO_DATE = "yyyy-MM-dd";
    public static final String ISO_DATETIME = "yyyy-MM-dd'T'HH:mm:ss'Z'";
    public static final String ISO_DATETIME_WITH_MS = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";
    public static final String LOG_TIMESTAMP = "dd-MMM-yyyy HH:mm:ss";
    public static final String REPORT_TIMESTAMP = "dd-MM-yyyy HH:mm:ss";

    // ======================
    // CUSTOM UI FORMATS
    // ======================
    public static final String UI_DATE_LONG = "EEEE, MMMM dd, yyyy"; // Sunday, November 09, 2025
    public static final String UI_DATE_SHORT = "EEE, dd MMM yyyy";   // Sun, 09 Nov 2025
    public static final String UI_DATE_TIME = "EEE, dd MMM yyyy HH:mm";
}
