package com.hybrid.utils;

import org.testng.annotations.DataProvider;

import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.hybrid.constant.FrameworkFileConstants.*;

public class DataProviderUtil {

    @DataProvider(name = "webTestData")
    public static Iterator<Object[]> getWebExcelData(Method method) {
        return getFilteredExcelData(PATH_WEB_DATA_FILE, NAME_WEB_TEST_DATA, method);
    }

    @DataProvider(name = "apiTestData", parallel = true)
    public static Iterator<Object[]> getApiExcelData(Method method) {
        return getFilteredExcelData(PATH_API_DATA_FILE, NAME_API_TEST_DATA, method);
    }

    private static Iterator<Object[]> getFilteredExcelData(String filePath, String sheetName, Method method) {
        String testName = method.getName();
        List<Map<Object, Object>> allData = TestDataExcelUtil.getData(filePath, sheetName);

        // Filter rows where TestCaseName = testName
        List<Map<Object, Object>> filteredData = allData.stream()
                .filter(row -> {
                    Object tcName = row.get("TestCaseName");
                    return tcName != null && tcName.toString().equalsIgnoreCase(testName);
                })
                .collect(Collectors.toList());

        return filteredData.stream().map(row -> new Object[]{row}).iterator();
    }


}
